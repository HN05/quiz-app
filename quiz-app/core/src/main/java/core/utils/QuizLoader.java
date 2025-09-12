package core.utils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import com.fasterxml.jackson.databind.ObjectMapper;
import core.Quiz;

public class QuizLoader {
    private final ObjectMapper mapper = new ObjectMapper();

    public void save(Quiz quiz, String filename) throws IOException {
        mapper.writeValue(new File(filename), quiz);
    }

    public void save(Quiz quiz) throws IOException {
        save(quiz, "quiz.json");
    }

    public Quiz load(String filename) throws IOException {
        return mapper.readValue(new File(filename), Quiz.class);
    }

    public Quiz load(InputStream inputStream) throws IOException {
        return mapper.readValue(inputStream, Quiz.class);
    }
}