package core;
import core.model.*;
import java.io.IOException;
import java.io.InputStream;

public interface QuizStorage {
    void save(Quiz quiz, String filename) throws IOException;
    void save(Quiz quiz) throws IOException;
    Quiz load(String filename) throws IOException;
    Quiz load(InputStream inputStream) throws IOException;
}
