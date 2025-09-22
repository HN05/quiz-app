package persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.model.Quiz;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;
import java.util.UUID;

import core.IQuizIO;

/** Handles loading and saving Quiz objects to/from JSON files. */
public class QuizPersistence implements IQuizIO{
  private final ObjectMapper mapper = new ObjectMapper();
  private final String fileSepartor = FileSystems.getDefault().getSeparator();
  private final String quizLibraryPath = ".." + fileSepartor + ".." + fileSepartor + "quizlibrary" + fileSepartor;

  /**
   * Saves a Quiz to a file with the specified filename.
   *
   * @param quiz the Quiz to save
   * @param filename the name of the file to save to
   * @throws IOException if an I/O error occurs
   */
  public void save(Quiz quiz, String filename) throws IOException {
    mapper.writeValue(new File(quizLibraryPath + filename), quiz);
  }

  /**
   * Saves a Quiz to the default file "quiz.json".
   *
   * @param quiz the Quiz to save
   * @throws IOException if an I/O error occurs
   */
  public void save(Quiz quiz) throws IOException {
    String id = new UUID(16, 0).toString();
    save(quiz, quizLibraryPath + "quiz"+ id + ".json");
  }

  /**
   * Loads a Quiz from a file with the specified filename.
   *
   * @param filename the name of the file to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  public Quiz load(String filename) throws IOException {
    return mapper.readValue(new File(quizLibraryPath + filename ), Quiz.class);
  }

  /**
   * Loads a Quiz from an InputStream.
   *
   * @param inputStream the InputStream to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  public Quiz load(InputStream inputStream) throws IOException {
    return mapper.readValue(inputStream, Quiz.class);
  }
}
