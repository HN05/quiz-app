package persistence;

import core.Quiz;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/** Handles loading and saving Quiz objects to/from JSON files. */
public class QuizStorage {
  private final ObjectMapper mapper = new ObjectMapper();
  private final List<Quiz> quizList;
  private final File savePath;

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
    for (File file : files) {
      Optional<Quiz> quiz = load(file);
      quiz.ifPresent(q -> quizList.add(q));
    }
  }

  public List<String> getQuizNameList() {
    return quizList.stream().map(q -> q.getName()).toList();
  }

  public Optional<Quiz> getQuiz(String name) {
    Objects.requireNonNull(name);
    return quizList.stream().filter(q -> q.getName().equals(name)).findFirst();
  }

  /**
   * Saves a Quiz to a file with the specified filename.
   *
   * @param quiz the Quiz to save
   * @param filename the name of the file to save to
   * @throws IOException if an I/O error occurs
   */
  public void save(Quiz quiz) throws IOException {
    Objects.requireNonNull(quiz);

    if (getQuizNameList().contains(quiz.getName())) {
      throw new IllegalArgumentException("Quiz already exists");
    }

    File filePath = new File(savePath, quiz.getName() + ".json");

    try {
      mapper.writeValue(filePath, quiz);
    } catch (JacksonException e) {
      throw new IOException(e);
    }

    quizList.add(quiz);
  }

  /**
   * Delete quiz file.
   */
  public void delete(String name) throws IOException {
    Optional<Quiz> quiz = getQuiz(name);
    if (quiz.isEmpty()) {
      throw new IOException("quiz with name " + name + " doesn't exist to be deleted");
    }
    quizList.removeIf(q -> q.getName().equals(name));

    File filePath = new File(savePath, name + ".json");
    if (!filePath.delete()) {
      throw new IOException("Failed to delete file: " + filePath.getAbsolutePath());
    }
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
