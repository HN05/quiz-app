// <Chat-gpt 5>
package rest;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import persistence.FileQuizStorage;

@Configuration
@EnableConfigurationProperties(QuizArchiveProperties.class)
public class QuizBackendConfiguration {

  @Bean
  public FileQuizStorage quizStorage() {
    return new FileQuizStorage();
  }
}
// </Chat-gpt 5>
