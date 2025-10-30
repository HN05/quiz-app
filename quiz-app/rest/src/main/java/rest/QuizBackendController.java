package rest;

import core.model.Quiz;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(QuizBackendController.QUIZ_SERVICE_PATH)
public class QuizBackendController {

  public static final String QUIZ_SERVICE_PATH = "/quizzes";

  private final QuizBackendService quizService;

  public QuizBackendController(QuizBackendService quizService) {
    this.quizService = quizService;
  }

  @GetMapping
  public List<String> listQuizzes() {
    return quizService.listQuizzes();
  }

// <Chat-gpt 5>
  @GetMapping("/{quizName}")
  public Quiz getQuiz(@PathVariable("quizName") String quizName) {
    return quizService.loadQuiz(quizName);
  }

  @PutMapping("/{quizName}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void updateQuiz(@PathVariable("quizName") String quizName, @RequestBody Quiz quiz) {
    quizService.saveQuiz(quizName, quiz);
  }
}
// </Chat-gpt 5>
