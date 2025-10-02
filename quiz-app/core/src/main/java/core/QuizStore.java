package core;

import core.model.Quiz;
import java.io.IOException;
import java.io.InputStream;

/**
 * Interface for quiz input/output operations. Defines methods for saving and loading Quiz objects
 * to/from files or streams.
 */
public interface QuizStore {
  /**
   * Saves a Quiz to a file with the specified filename.
   *
   * @param quiz the Quiz to save
   * @param filename the name of the file to save to
   * @throws IOException if an I/O error occurs
   */
  void save(Quiz quiz, String filename) throws IOException;

  /**
   * Saves a Quiz to a default file.
   *
   * @param quiz the Quiz to save
   * @throws IOException if an I/O error occurs
   */
  void save(Quiz quiz) throws IOException;

  /**
   * Loads a Quiz from a file with the specified filename.
   *
   * @param filename the name of the file to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  Quiz load(String filename) throws IOException;

  /**
   * Loads a Quiz from an InputStream.
   *
   * @param inputStream the InputStream to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  Quiz load(InputStream inputStream) throws IOException;
}
