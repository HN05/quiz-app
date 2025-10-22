package core.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class DummyQuizData {
  private DummyQuizData() {}

  private static Random rand = new Random();

  public static final String optionPrefix = "This is option ";
  public static final String questionString = "Dummy question ";
  public static final String quizName = "Dummy quiz";

  public static Option[] getDummyOptionArray(int length) {
    Option[] options = new Option[length];
    for (int i = 0; i < length; i++) {
      options[i] = new Option(optionPrefix + i);
    }
    return options;
  }

  public static Question getDummyQuestion() {
    return getDummyQuestion(DummyQuizData.questionString);
  }

  public static Question getDummyQuestion(String questionString) {
    Option[] options = getDummyOptionArray(rand.nextInt(2, 5));
    UUID correctOptionId = options[rand.nextInt(options.length)].getId();
    return new Question(questionString, correctOptionId, options);
  }

  public static List<Question> getDummyQuestionList() {
    int length = rand.nextInt(1, 20);
    return getDummyQuestionList(length);
  }

  public static List<Question> getDummyQuestionList(int length) {
    List<Question> questions = new ArrayList<>();
    for (int i = 0; i < length; i++) {
      questions.add(getDummyQuestion(questionString + i));
    }
    return questions;
  }

  public static Quiz getDummyQuiz() {
    return new Quiz(getDummyQuestionList(), quizName);
  }
}
