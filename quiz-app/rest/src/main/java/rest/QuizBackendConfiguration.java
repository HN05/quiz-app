// <Chat-gpt 5>

package rest;

import java.io.File;
import java.nio.file.Paths;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import persistence.QuizStorage;

// </Chat-gpt 5>
/** Spring configuration class for the Quiz Backend REST application. */
// <Chat-gpt 5>
@Configuration
public class QuizBackendConfiguration {
  private static final String USER_DIR = System.getProperty("user.dir");
  private static final File SAVE_DIR = Paths.get(USER_DIR, "quiz-archive").normalize().toFile();

  // </Chat-gpt 5>
  /** Creates and manages a singleton bean for file based storage. */
  // <Chat-gpt 5>
  @Bean
  public QuizStorage quizStorage() {
    return new QuizStorage(SAVE_DIR);
  }
}
// </Chat-gpt 5>
