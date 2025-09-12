package core;

import java.util.Iterator;
import java.util.List;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Quiz implements Iterable<Question>, Serializable {
    private final List<Question> questions;
    private final String name;

    @JsonCreator
    public Quiz(@JsonProperty("questions") List<Question> questions, @JsonProperty("name") String name) {
        this.questions = List.copyOf(questions);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Iterator<Question> iterator() {
        return questions.iterator();
    }

    public List<Question> getQuestions() {
        return List.copyOf(questions);
    }
}