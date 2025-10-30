// <Chat-gpt 5>
package rest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import persistence.FileQuizStorage;

@Configuration
public class QuizBackendConfiguration {

  @Bean
  public FileQuizStorage quizStorage() {
    return new FileQuizStorage();
  }
}
// </Chat-gpt 5>
