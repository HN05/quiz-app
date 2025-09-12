package core;

import java.util.UUID;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Option implements Serializable {
    private final String optionString;
    private final UUID id;

    @JsonCreator
    public Option(@JsonProperty("optionString") String optionString, @JsonProperty("id") UUID id) {
        this.optionString = optionString;
        this.id = id;
    }

    public Option(String optionString) {
        this(optionString, UUID.randomUUID());
    }

    public String getOptionString() {
        return optionString;
    }

    public UUID getId() {
        return id;
    }
}