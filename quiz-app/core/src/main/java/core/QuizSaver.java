package core;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.model.Quiz;

import java.io.File;
import java.io.IOException;

public class QuizSaver {
    private final ObjectMapper mapper = new ObjectMapper();

    public void save(Quiz quiz, String path) throws IOException {
        if (quiz == null) {
            throw new IOException("No quiz to save");
        }
        mapper.writeValue(new File(path), quiz);
    }
}