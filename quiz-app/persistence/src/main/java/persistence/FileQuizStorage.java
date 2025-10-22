package persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.QuizStorage;
import core.model.Quiz;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/** Handles loading and saving Quiz objects to/from JSON files. */
public class FileQuizStorage implements QuizStorage {
  private final ObjectMapper mapper = new ObjectMapper();

  /**
   * Saves a Quiz to a file with the specified filename.
   *
   * @param quiz the Quiz to save
   * @param filename the name of the file to save to
   * @throws IOException if an I/O error occurs
   */
  public void save(Quiz quiz, String filename) throws IOException {
    Objects.requireNonNull(quiz);
    Objects.requireNonNull(filename);

    if (filename.isEmpty()) {
      throw new IllegalArgumentException("Filename can't be empty");
    }

    mapper.writeValue(new File(filename), quiz);
  }

  /**
   * Loads a Quiz from a file with the specified filename.
   *
   * @param filename the name of the file to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  public Quiz load(String filename) throws IOException {
    Objects.requireNonNull(filename);
    if (filename.isEmpty()) {
      throw new IllegalArgumentException("Filename can't be empty");
    }
    return mapper.readValue(new File(filename), Quiz.class);
  }

  /**
   * Loads a Quiz from an InputStream.
   *
   * @param inputStream the InputStream to load from
   * @return the loaded Quiz
   * @throws IOException if an I/O error occurs
   */
  public Quiz load(InputStream inputStream) throws IOException {
    Objects.requireNonNull(inputStream);
    return mapper.readValue(inputStream, Quiz.class);
  }
}
