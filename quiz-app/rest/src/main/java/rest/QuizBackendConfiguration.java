// <Chat-gpt 5>
package rest;

import java.io.File;
import java.nio.file.Paths;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import persistence.QuizStorage;

@Configuration
public class QuizBackendConfiguration {
  private static final String USER_DIR = System.getProperty("user.dir");
  private static final File SAVE_DIR = Paths.get(USER_DIR, "quiz-archive").normalize().toFile();

  @Bean
  public QuizStorage quizStorage() {
    return new QuizStorage(SAVE_DIR);
  }
}
// </Chat-gpt 5>
