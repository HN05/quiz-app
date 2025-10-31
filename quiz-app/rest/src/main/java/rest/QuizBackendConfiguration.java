// <Chat-gpt 5>

package rest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import persistence.FileQuizStorage;

// </Chat-gpt 5>
/** Spring configuration class for the Quiz Backend REST application. */
// <Chat-gpt 5>
@Configuration
public class QuizBackendConfiguration {

  // </Chat-gpt 5>
  /** Creates and manages a singleton bean for file based storage. */
  // <Chat-gpt 5>
  @Bean
  public FileQuizStorage quizStorage() {
    return new FileQuizStorage();
  }
}
// </Chat-gpt 5>
