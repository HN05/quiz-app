package core;

import core.model.Option;
import core.model.Question;
import core.model.Quiz;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Factory class for building quizzes by managing a collection of questions. Supports adding,
 * editing, removing questions, and creating a final Quiz object. Uses an editing index to track the
 * currently edited question (-1 for adding new).
 */
public class QuizFactory {
  /** List of questions in the quiz being built. */
  private List<Question> questions = new ArrayList<>();

  /** Index of the question currently being edited. -1 indicates a new question is being added. */
  private int editingIndex = -1; // -1 when adding question

  /**
   * Returns the index of the currently editing question.
   *
   * @return the editing index, or -1 if adding a new question
   */
  public int getEditingIndex() {
    return editingIndex;
  }

  /**
   * Sets the index of the question to edit. Throws an exception if the index is out of bounds.
   *
   * @param newIndex the index of the question to edit
   * @throws IllegalArgumentException if the index is negative or >= questions.size()
   */
  public void setEditingIndex(int newIndex) {
    if (newIndex < 0 || newIndex >= questions.size()) {
      throw new IllegalArgumentException("Index out of range");
    }
    this.editingIndex = newIndex;
  }

  /**
   * Returns the currently editing question, if any.
   *
   * @return an Optional containing the current Question, or empty if adding a new one
   */
  public Optional<Question> getCurrentQuestion() {
    if (editingIndex == -1) {
      return Optional.empty();
    } else {
      return Optional.of(questions.get(editingIndex));
    }
  }

  /**
   * Adds or updates a question with the given text, options, and correct index. Assumes exactly 4
   * options. Generates UUIDs for options automatically.
   *
   * @param questionText the text of the question
   * @param optionTexts array of 2-4 option texts
   * @param correctIndex the index (0-3) of the correct option
   */
  public void addQuestion(String questionText, String[] optionTexts, int correctIndex) {
    Objects.requireNonNull(questionText);
    Objects.requireNonNull(optionTexts);

    if (questionText.isEmpty()) {
      throw new IllegalArgumentException("Question text can't be empty");
    }

    if (correctIndex < 0 || correctIndex >= optionTexts.length) {
      throw new IllegalArgumentException("correctIndex is out of range");
    }

    // Create options with IDs
    Option[] options = new Option[optionTexts.length];
    for (int i = 0; i < optionTexts.length; i++) {
      String optionText = optionTexts[i];
      Objects.requireNonNull(optionText);
      if (optionText.isEmpty()) {
        throw new IllegalArgumentException("One option has an empty text");
      }
      options[i] = new Option(optionText);
    }
    UUID correctId = options[correctIndex].getId();
    addQuestion(new Question(questionText, correctId, options));
  }

  /**
   * Internal method to add or update the current question in the list. If editing an existing
   * question, replaces it; otherwise, appends a new one.
   *
   * @param newQuestion the Question to add or update
   */
  private void addQuestion(Question newQuestion) {
    Objects.requireNonNull(newQuestion);
    if (editingIndex >= 0) {
      questions.set(editingIndex, newQuestion);
    } else {
      questions.add(newQuestion);
    }
  }

  /** Resets the editing state to adding a new question. */
  public void resetEditing() {
    editingIndex = -1;
  }

  /**
   * Removes the currently editing question from the list. Does nothing if no question is being
   * edited (editingIndex == -1).
   */
  public void removeCurrentQuestion() {
    if (editingIndex == -1) {
      return;
    }
    questions.remove(editingIndex);
  }

  /**
   * Applies the given consumer to each question in the list.
   *
   * @param consumer the Consumer to apply to each Question
   */
  public void forEachQuestion(Consumer<Question> consumer) {
    Objects.requireNonNull(consumer);
    questions.stream().forEach(consumer);
  }

  /**
   * Creates a new Quiz from the current questions list. Returns empty if no questions are present.
   *
   * @param name the name of the quiz
   * @return an Optional containing the new Quiz, or empty if no questions
   * @throws NullPointerException if name is null
   */
  public Optional<Quiz> createQuiz(String name) {
    Objects.requireNonNull(name);
    if (name.isEmpty()) {
      throw new IllegalArgumentException("Quiz name can't be empty");
    }
    if (questions.size() == 0) {
      return Optional.empty();
    } else {
      return Optional.of(new Quiz(questions, name));
    }
  }
}
