package persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
//import core.model.Quiz;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;


/** Handles loading and saving Quiz objects to/from JSON files. */
public class QuizPersistence {
  private final ObjectMapper mapper = new ObjectMapper();

  /**
   * Saves a Quiz to a file with the specified filename.
   *
   * @param quiz the Quiz to save
   * @param filename the name of the file to save to
   * @throws IOException if an I/O error occurs
   */
  public void save(Class quiz, String filename) throws IOException {
    mapper.writeValue(new File(filename), quiz);
  }

  /**
   * Saves a Quiz to the default file "quiz.json".
   *
   * @param quiz the Quiz to save
   * @throws IOException if an I/O error occurs
   */
  public void save(Class quiz) throws IOException {
    save(quiz, "quiz.json");
  }

  /**
   * Loads a Quiz from a file with the specified filename.
   * @param <T>
   *
   * @param filename the name of the file to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  public Class<?> load(String filename, Class<?> quiz) throws IOException {
    return mapper.readValue(new File(filename), quiz.getClass());
  }

  /**
   * Loads a Quiz from an InputStream.
   *
   * @param inputStream the InputStream to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  public Class<?> load(InputStream inputStream, Class<?> quiz) throws IOException {
    return mapper.readValue(inputStream, quiz.getClass());
  }
}
