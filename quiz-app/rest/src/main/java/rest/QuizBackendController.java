package rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import core.model.Quiz;

/**
 * The service implementation.
 */

@RestController
@RequestMapping(QuizBackendController.QUIZ_SERVICE_PATH)
public class QuizBackendController {

  public static final String QUIZ_SERVICE_PATH = "/quiz";

  private final QuizBackendService quizService;

  @Autowired
  private QuizBackendController(QuizBackendService quizService) {
    this.quizService = quizService;
  }

  @GetMapping
  public Quiz getQuiz() {
    return quizService.getQuiz();
  }

  @PutMapping
  public Quiz updateQuiz(@RequestBody Quiz quiz) {
    quizService.setQuiz(quiz);
    quizService.autoSaveQuiz();
    return quizService.getQuiz();
  }
}

