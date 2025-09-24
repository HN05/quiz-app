package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

import core.model.Option;
import core.model.Question;
import core.model.Quiz;



//TODO: rename to QuizFactory at later date
public class CreateQuizSession {
  private List<Question> questions = new ArrayList<>();
  private int editingIndex = -1; // -1 when adding question

  public int getEditingIndex() {
    return editingIndex;
  }

  public void setEditingIndex(int newIndex) {
    if (newIndex < 0 || newIndex >= questions.size()) {
      throw new IllegalArgumentException("Index out of range");
    }
    this.editingIndex = newIndex;
  }

  public Optional<Question> getCurrentQuestion() {
    if (editingIndex == -1) {
      return Optional.empty();
    } else {
      return Optional.of(questions.get(editingIndex));
    }
  }

  public void addQuestion(String questionText, String[] optionTexts, int correctIndex) {
    // Create options with IDs
    Option[] options = new Option[4];
    for (int i = 0; i < 4; i++) {
      options[i] = new Option(optionTexts[i]);
    }
    UUID correctId = options[correctIndex].getId();
    addQuestion(new Question(questionText, correctId, options));
  }

  private void addQuestion(Question newQuestion) {
    if (editingIndex >= 0) {
      questions.set(editingIndex, newQuestion);
    } else {
      questions.add(newQuestion);
    }
  }

  public void resetEditing() {
    editingIndex = -1;
  }

  public void removeCurrentQuestion() {
    if (editingIndex == -1) {
      return;
    } 
    questions.remove(editingIndex);
  }

  public void forEachQuestion(Consumer<Question> consumer) {
    for (var question : questions) {
      consumer.accept(question);
    }
  }

  public Optional<Quiz> createQuiz(String name) {
    Objects.requireNonNull(name);
    if (questions.size() == 0) {
      return Optional.empty();
    } else {
      return Optional.of(new Quiz(questions, name));
    }
  }
}
