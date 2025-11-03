package persistence;

import core.Quiz;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/** Handles loading and saving Quiz objects to/from JSON files. */
public class QuizStorage {
  private final ObjectMapper mapper = new ObjectMapper();
  private final List<Quiz> quizList;
  private final Map<String, String> quizFileMap;
  private final File savePath;

  /** QuizStorage constructor. */
  public QuizStorage(File savePath) {
    Objects.requireNonNull(savePath);
    if (!savePath.isDirectory()) {
      throw new IllegalArgumentException("Savepath must be a directory");
    }
    this.savePath = savePath;
    File[] files = savePath.listFiles();
    if (files == null) {
      throw new IllegalArgumentException("Invalid save directory, can't read it");
    }
    this.quizList = new ArrayList<>();
    this.quizFileMap = new HashMap<>();
    for (File file : files) {
      Optional<Quiz> quiz = load(file);
      quiz.ifPresent(
          q -> {
            quizList.add(q);
            quizFileMap.put(q.getName(), file.getName());
          });
    }
  }

  /**
   * Gets the name of all quizzes
   *
   * @return list of names of all quizzes
   */
  public List<String> getQuizNameList() {
    return quizList.stream().map(q -> q.getName()).toList();
  }

  /**
   * Get the Quiz object by name
   *
   * @param name Name of quiz you want
   * @return returns the Quiz object if exists or empty Optional if it doenst exist
   */
  public Optional<Quiz> getQuiz(String name) {
    Objects.requireNonNull(name);
    return quizList.stream().filter(q -> q.getName().equals(name)).findFirst();
  }

  /**
   * Saves a Quiz to a file, upserting if it already exists by name (overwrites file and updates
   * in-memory list/map).
   *
   * @param quiz the Quiz to save
   * @throws IOException if an I/O error occurs
   */
  public void save(Quiz quiz) throws IOException {
    Objects.requireNonNull(quiz);

    String quizName = quiz.getName();
    String fileName = quizFileMap.get(quizName);
    File filePath;

    Optional<Quiz> existingQuiz = getQuiz(quizName);
    if (existingQuiz.isPresent()) {
      // Update: Overwrite existing file and replace in list
      if (fileName == null) {
        throw new IllegalStateException("Existing quiz found but no file mapping");
      }
      filePath = new File(savePath, fileName);
      // Replace the existing quiz in the list with the new one
      quizList.removeIf(q -> q.getName().equals(quizName));
      quizList.add(quiz);
    } else {
      // Insert: Generate new UUID filename
      UUID id = UUID.randomUUID();
      fileName = id + ".json";
      filePath = new File(savePath, fileName);
      quizList.add(quiz);
      quizFileMap.put(quizName, fileName);
    }

    try {
      mapper.writeValue(filePath, quiz);
    } catch (JacksonException e) {
      // Rollback list changes on failure
      if (existingQuiz.isEmpty()) {
        quizList.remove(quiz);
        quizFileMap.remove(quizName);
      } else {
        // Re-add the original if update failed
        existingQuiz.ifPresent(q -> quizList.add(q));
        quizList.remove(quiz);
      }
      throw new IOException("Failed to save quiz: " + e.getMessage(), e);
    }
  }

  /** Delete quiz file. */
  public void delete(String name) throws IOException {
    Optional<Quiz> quiz = getQuiz(name);
    if (quiz.isEmpty()) {
      throw new IOException("quiz with name " + name + " doesn't exist to be deleted");
    }
    File filePath = new File(savePath, quizFileMap.get(name));
    if (!filePath.delete()) {
      throw new IOException("Failed to delete file: " + filePath.getAbsolutePath());
    }
    quizList.removeIf(q -> q.getName().equals(name));
    quizFileMap.remove(name);
  }

  /**
   * Loads a Quiz from a file with the specified filename.
   *
   * @param filename the name of the file to load from
   * @return the loaded Quiz
   */
  protected Optional<Quiz> load(File file) {
    Objects.requireNonNull(file);
    if (!file.exists()) {
      return Optional.empty();
    }
    if (file.isDirectory() || file.isHidden()) {
      return Optional.empty();
    }
    if (!file.getName().endsWith(".json")) {
      return Optional.empty();
    }
    try {
      return Optional.of(mapper.readValue(file, Quiz.class));
    } catch (JacksonException e) {
      System.out.println("Could not fetch file " + file.getName());
      e.printStackTrace();
      return Optional.empty();
    }
  }
}
