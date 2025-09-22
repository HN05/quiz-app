package core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

import core.model.Question;
import core.model.Quiz;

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

  public void addQuestion(Question newQuestion) {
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
