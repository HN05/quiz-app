package persistence;

import core.model.Quiz;
import java.io.IOException;
import java.io.InputStream;

// <Grok 4>
/**
 * Interface for quiz input/output operations. Defines methods for saving and loading Quiz objects
 * to/from files or streams.
 */
// <\Grok 4>
public interface QuizStorage {
  // <Grok 4>
  /**
   * Saves a Quiz to a file with the specified filename.
   *
   * @param quiz the Quiz to save
   * @param filename the name of the file to save to
   * @throws IOException if an I/O error occurs
   */
  // <\Grok 4>
  void save(Quiz quiz, String filename) throws IOException;

  // <Grok 4>
  /**
   * Loads a Quiz from a file with the specified filename.
   *
   * @param filename the name of the file to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  // <\Grok 4>
  Quiz load(String filename) throws IOException;

  // <Grok 4>
  /**
   * Loads a Quiz from an InputStream.
   *
   * @param inputStream the InputStream to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  // <\Grok 4>
  Quiz load(InputStream inputStream) throws IOException;
}
