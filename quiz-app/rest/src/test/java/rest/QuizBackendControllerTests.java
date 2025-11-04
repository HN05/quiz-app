package rest;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;
import core.DummyQuizData;
import core.Quiz;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Iterator;
;

@SpringBootTest
class QuizBackendControllerTests {

  private static QuizBackendController c;
  
  @BeforeAll
  static void setUp(){
    c = new QuizBackendController(new QuizBackendService
      (new QuizBackendConfiguration().quizStorage()));
  }

  void end(String nameToDelete){
  void end(String nameToDelete){
    try{
      c.deleteQuiz(nameToDelete);
      c.deleteQuiz(nameToDelete);
    }
    catch(ResponseStatusException e){}
  }

  @Test
  @DisplayName("listQuizzesTest")
  void listQuizzesTest() {
    
    Quiz dummyQuiz = DummyQuizData.getDummyQuiz();
    c.saveQuiz(dummyQuiz.getName(), dummyQuiz);   
     
    assertTrue(c.listQuizzes().stream().anyMatch( x -> x.equals(dummyQuiz.getName())));
    end(dummyQuiz.getName());
  }

  @Test
  @DisplayName("getQuizSaveQuizTest")
  void getQuizSaveQuizTest(){
    Quiz dummyQuiz = DummyQuizData.getDummyQuiz();
    c.saveQuiz(dummyQuiz.getName(), dummyQuiz);
    assertEquals(dummyQuiz, c.getQuiz(dummyQuiz.getName()));
    end(dummyQuiz.getName());
  }

  @Test
  @DisplayName("deleteQuizTest")
  void deleteQuiz(){
    Quiz dummyQuiz = DummyQuizData.getDummyQuiz();
    c.saveQuiz(dummyQuiz.getName(), dummyQuiz);
    c.deleteQuiz(dummyQuiz.getName());
    assertThrows(ResponseStatusException.class,() -> c.getQuiz(dummyQuiz.getName()));
  }
}
