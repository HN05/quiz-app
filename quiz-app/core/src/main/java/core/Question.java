package core;

import java.util.Arrays;
import java.util.UUID;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Question implements Serializable {
    private final String question;
    private final UUID correctOptionId;
    private final Option[] options;

    @JsonCreator
    public Question(@JsonProperty("question") String question,
                    @JsonProperty("correctOptionId") UUID correctOptionId,
                    @JsonProperty("options") Option[] options) {
        this.question = question;
        this.correctOptionId = correctOptionId;
        this.options = Arrays.copyOf(options, options.length);
    }

    @JsonIgnore
    public Option getCorrectOption() {
        for (Option option : options) {
            if (option.getId().equals(correctOptionId)) {
                return option;
            }
        }
        throw new IllegalStateException("No correct option in correct options");
    }

    public UUID getCorrectOptionId() {
        return correctOptionId;
    }

    public Option[] getOptions() {
        return Arrays.copyOf(options, options.length);
    }

    public String getQuestion() {
        return question;
    }
}