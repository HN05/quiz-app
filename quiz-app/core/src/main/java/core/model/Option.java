package core.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

// <Grok 4>
/** Represents an option for a quiz question, with a text string and a unique identifier. */
  // <\Grok 4>
public class Option implements Serializable {
  private final String optionString;
  private final UUID id;

  // <Grok 4>
  /**
   * Constructs an Option with the specified text and ID.
   *
   * @param optionString the text of the option
   * @param id the unique identifier for the option
   */
  // <\Grok 4>
  @JsonCreator
  public Option(@JsonProperty("optionString") String optionString, @JsonProperty("id") UUID id) {
    Objects.requireNonNull(id);
    Objects.requireNonNull(optionString);
    this.optionString = optionString;
    this.id = id;
  }

  // <Grok 4>
  /**
   * Constructs an Option with the specified text and a random UUID.
   *
   * @param optionString the text of the option
   */
  // <\Grok 4>
  public Option(String text) {
    this(text, UUID.randomUUID());
  }

  // <Grok 4>
  /**
   * Gets the text of the option.
   *
   * @return the option text
   */
  // <\Grok 4>
  public String getText() {
    return text;
  }

  // <Grok 4>
  /**
   * Gets the unique identifier of the option.
   *
   * @return the option's UUID
   */
  // <\Grok 4>
  public UUID getId() {
    return id;
  }
}
