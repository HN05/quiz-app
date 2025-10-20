package core.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

class DummyQuizData {
  private DummyQuizData() {}

  private static Random rand = new Random();

  static Option[] getDummyOptionArray(int length) {
    Option[] options = new Option[length];
    for (int i = 0; i < length; i++) {
      options[i] = new Option("This is option " + i);
    }
    return options;
  }

  static Question getDummyQuestion() {
    Option[] options = getDummyOptionArray(rand.nextInt(2, 5));
    UUID correctOptionId = options[rand.nextInt(options.length)].getId();
    return new Question("dummy Question", correctOptionId, options);
  }

  static List<Question> getDummyQuestionList() {
    int length = rand.nextInt(1, 20);
    List<Question> questions = new ArrayList<>();
    for (int i = 0; i < length; i++) {
      questions.add(getDummyQuestion());
    }
    return questions;
  }
}
