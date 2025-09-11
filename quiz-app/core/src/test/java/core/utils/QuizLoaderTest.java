package core.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import core.*;

public class QuizLoaderTest {

    @Test
    void SaveTest(){

        Option[] options = new Option[2];
        options[0] = new Option("0", new UUID(0, 0));
        options[1] = new Option("4", new UUID(0, 0));


        Question q1 = new Question("2 + 2 = ?", options[1].getId(), options);

        List<Question> questions = new ArrayList<>();
        questions.add(q1);
        Quiz myQuiz = new Quiz(questions, "My Quiz");

        QuizLoader myQuizLoader = new QuizLoader();
        myQuizLoader.Save(myQuiz);

    }
}
