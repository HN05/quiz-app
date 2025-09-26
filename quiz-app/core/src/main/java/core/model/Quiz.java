package core.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/** Represents a quiz containing a list of questions and a name. */
public class Quiz implements Iterable<Question>, Serializable, Cloneable {
  private final List<Question> questions;
  private final String name;

  /**
   * Constructs a Quiz with the specified questions and name.
   *
   * @param questions the list of questions in the quiz
   * @param name the name of the quiz
   */
  @JsonCreator
  public Quiz(
      @JsonProperty("questions") List<Question> questions, @JsonProperty("name") String name) {
    Objects.requireNonNull(questions);
    Objects.requireNonNull(name);
    this.questions = List.copyOf(questions);
    this.name = name;
  }
  @Override
  public Quiz clone() {
    try {
      return (Quiz) super.clone();
    } catch (CloneNotSupportedException e) {
      throw new AssertionError(); // Can't happen
    }
  }

  /**
   * Gets the name of the quiz.
   *
   * @return the quiz name
   */
  public String getName() {
    return name;
  }

  /**
   * Returns an iterator over the quiz's questions.
   *
   * @return an iterator for the questions
   */
  @Override
  public Iterator<Question> iterator() {
    return questions.iterator();
  }

  /**
   * Gets an immutable copy of the quiz's questions.
   *
   * @return a list of questions
   */
  public List<Question> getQuestions() {
    return List.copyOf(questions);
  }
}
