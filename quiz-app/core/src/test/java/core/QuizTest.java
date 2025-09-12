package core;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

public class QuizTest {
    @Test
    void testQuizCreationAndName() {
        Question q1 = new Question("Q1?", UUID.randomUUID(), new Option[]{new Option("A")});
        List<Question> questions = List.of(q1);
        Quiz quiz = new Quiz(questions, "Math Quiz");
        assertEquals("Math Quiz", quiz.getName());
        assertEquals(1, quiz.getQuestions().size());
    }

    @Test
    void testQuizIteration() {
        Question q1 = new Question("Q1?", UUID.randomUUID(), new Option[]{new Option("A")});
        Question q2 = new Question("Q2?", UUID.randomUUID(), new Option[]{new Option("B")});
        List<Question> questions = List.of(q1, q2);
        Quiz quiz = new Quiz(questions, "Test Quiz");
        Iterator<Question> it = quiz.iterator();
        assertTrue(it.hasNext());
        assertEquals(q1, it.next());
        assertTrue(it.hasNext());
        assertEquals(q2, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void testImmutableQuestionsList() {
        Question q = new Question("Q?", UUID.randomUUID(), new Option[]{new Option("A")});
        List<Question> original = new ArrayList<>(List.of(q));
        Quiz quiz = new Quiz(original, "Quiz");
        original.add(new Question("Extra", UUID.randomUUID(), new Option[]{new Option("B")})); // Mutate original
        assertEquals(1, quiz.getQuestions().size()); // Should not affect quiz
    }
}