package core.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/** Represents an option for a quiz question, with a text string and a unique identifier. */
public class Option implements Serializable {
  private final String text;
  private final UUID id;

  /**
   * Constructs an Option with the specified text and ID.
   *
   * @param text the text of the option
   * @param id the unique identifier for the option
   */
  @JsonCreator
  public Option(@JsonProperty("text") String text, @JsonProperty("id") UUID id) {
    Objects.requireNonNull(id);
    Objects.requireNonNull(text);
    if (text.isEmpty()) {
      throw new IllegalArgumentException("Option text can't be empty");
    }
    this.text = text;
    this.id = id;
  }

  /**
   * Constructs an Option with the specified text and a random UUID.
   *
   * @param text the text of the option
   */
  public Option(String text) {
    this(text, UUID.randomUUID());
  }

  /**
   * Gets the text of the option.
   *
   * @return the option text
   */
  public String getText() {
    return text;
  }

  /**
   * Gets the unique identifier of the option.
   *
   * @return the option's UUID
   */
  public UUID getId() {
    return id;
  }
}
