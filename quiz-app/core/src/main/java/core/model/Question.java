package core.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;


// <Grok 4>
/** Represents a quiz question with a text, a correct option ID, and an array of options. */
// <\Grok 4>
public class Question implements Serializable {
  private final String question;
  private final UUID correctOptionId;
  private final Option[] options;

  // <Grok 4>
  /**
   * Constructs a Question with the specified text, correct option ID, and options.
   *
   * @param question the question text
   * @param correctOptionId the UUID of the correct option
   * @param options the array of possible options
   */
  // <\Grok 4>
  @JsonCreator
  public Question(
      @JsonProperty("question") String question,
      @JsonProperty("correctOptionId") UUID correctOptionId,
      @JsonProperty("options") Option[] options) {
    Objects.requireNonNull(question);
    Objects.requireNonNull(correctOptionId);
    Objects.requireNonNull(options);
    if (options.length > 4) {
      throw new IllegalArgumentException("Length of options can't be greater than 4");
    }
    if (options.length == 0) {
      throw new IllegalArgumentException("Options can't be empty");
    }
    this.question = question;
    this.correctOptionId = correctOptionId;
    this.options = Arrays.copyOf(options, options.length);
  }

  // <Grok 4>
  /**
   * Gets the correct option for this question.
   *
   * @return the correct Option
   * @throws IllegalStateException if no option matches the correctOptionId
   */
  // <\Grok 4>
  @JsonIgnore
  public Option getCorrectOption() {
    for (Option option : options) {
      if (option.getId().equals(correctOptionId)) {
        return option;
      }
    }
    throw new IllegalStateException("No correct option in correct options");
  }

  // <Grok 4>
  /**
   * Gets the UUID of the correct option.
   *
   * @return the correct option's UUID
   */
  // <\Grok 4>
  public UUID getCorrectOptionId() {
    return correctOptionId;
  }

  // <Grok 4>
  /**
   * Gets a copy of the options array.
   *
   * @return an array of options
   */
  // <\Grok 4>
  public Option[] getOptions() {

    return Arrays.copyOf(options, options.length);
  }

  // <Grok 4>
  /**
   * Gets the question text.
   *
   * @return the question text
   */
  // <\Grok 4>
  public String getQuestionText() {
    return questionText;
  }
}
