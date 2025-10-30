// <Chat-gpt 5>
package rest;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "quiz.archive")
public class QuizArchiveProperties {

  private Path root = Paths.get("quiz-archive");

  public Path getRoot() {
    return root;
  }

  public void setRoot(String root) {
    Objects.requireNonNull(root, "Archive root cannot be null");
    this.root = Paths.get(root).toAbsolutePath().normalize();
  }
}
// </Chat-gpt 5>
