package ui.util;

import core.Quiz;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import tools.jackson.databind.ObjectMapper;

/**
 * Class for making requests to server.
 */
public class RemoteQuizAccess {

  private static final String quizEndpoint = "quizzes";

  private final URI baseUri;
  private final ObjectMapper mapper = new ObjectMapper();

  /** Class for communicating with the rest api. */
  public RemoteQuizAccess() {
    try {
      this.baseUri = new URI("http://localhost:8080/");
    } catch (URISyntaxException e) {
      throw new IllegalStateException("Error in config for base url");
    }
  }

  /**
   * Makes request to server for a list of names.
   *
   * @return {@link List}&lt;{@link String}&gt;, of quiz names.
   * @throws IOException if http status not OK
   */
  public List<String> getQuizNamesRemote() throws IOException {
    URL url = getQuizzesUrl();
    HttpURLConnection connection = openConnection(url, "GET");

    int status = connection.getResponseCode();
    if (status != HttpURLConnection.HTTP_OK) {
      throw new IOException("HTTP error code: " + status);
    }

    List<String> quizNames = readData(connection, List.class);
    connection.disconnect();
    return quizNames;
  }  

  /**
   * Make a request to server for a quiz with the supplied name.
   *
   * @param quizName name of quiz to rerieve
   * @return {@Link core.Quiz}
   * @throws IOException if http status not OK
   * @throws IllegalArgumentException if quizName is empty  
   */
  public Quiz getRemoteQuiz(String quizName) throws IOException {
    Objects.requireNonNull(quizName);
    if (quizName.isEmpty()) {
      throw new IllegalArgumentException("Quiz name can't be empyt in request");
    }

    URL url = getQuizUrl(quizName);
    HttpURLConnection connection = openConnection(url, "GET");

    int status = connection.getResponseCode();
    if (status != HttpURLConnection.HTTP_OK) {
      throw new IOException("HTTP error code: " + status);
    }

    Quiz quiz = readData(connection, Quiz.class);
    connection.disconnect();
    return quiz;
  }

  /**
   * Sends quiz object to be saved to server.
   *
   * @param quiz quiz object
   * @return an {@link Optional}&lt;{@link Integer}&gt;, HTTP response code.
   * @throws IOException if opening connection fails
   */
  public Optional<Integer> saveRemoteQuiz(Quiz quiz) throws IOException {
    Objects.requireNonNull(quiz, "quiz cannot be null");
    if (quiz.getName() == null || quiz.getName().isEmpty()) {
        throw new IllegalArgumentException("Quiz name cannot be null or empty");
    }

    URL url = getQuizUrl(quiz.getName());
    HttpURLConnection connection = openConnection(url, "PUT");

    sendData(connection, quiz);

    return closeConnection(connection);
  }

  /**
   * Makes request to server to delete the specified quiz.
   *
   * @param quizName name of quiz
   * @return an {@link Optional}&lt;{@link Integer}&gt;, HTTP response code.
   * @throws IOException if opening connection fails
   */
  public Optional<Integer> deleteRemoteQuiz(String quizName) throws IOException {
    Objects.requireNonNull(quizName, "quizName cannot be null");
    if (quizName.isEmpty()) {
        throw new IllegalArgumentException("quizName cannot be empty");
    }

    URL url = getQuizUrl(quizName);
    HttpURLConnection connection = openConnection(url, "DELETE");

    return closeConnection(connection);
  }

  /**
   * URL for request for request for names.
   *
   * @return {@Link java.net.URL} 
   */
  private URL getQuizzesUrl() {
    try {
      return baseUri.resolve(quizEndpoint).toURL();
    } catch (MalformedURLException e) {
      throw new IllegalStateException("Error in config for quizzes endpoint");
    }
  }

  /**
   * Returns URL for the quiz with the supplied name.
   *
   * @param name name of quiz
   * @return {@Link java.net.URL}
   */
  private URL getQuizUrl(String name) {
    String path = baseUri.getPath() + quizEndpoint + "/" + name;
    try {
      URI encoded = new URI(baseUri.getScheme(), baseUri.getAuthority(), path, null, null);
      return encoded.toURL();
    } catch (MalformedURLException | URISyntaxException e) {
      throw new IllegalStateException("Could not generate an url for: " + name);
    }
  }

  /**
   * Sends supplied data over HTTP connection.
   *
   * @param connection http connection
   * @param data object to transmit
   * @throws IOException if IOException caused by outputstream
   */
  private void sendData(HttpURLConnection connection, Object data) throws IOException {
    connection.setDoOutput(true);
    connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
    String json = mapper.writeValueAsString(data);
    try (OutputStream outputStream = connection.getOutputStream()) {
      byte[] input = json.getBytes(StandardCharsets.UTF_8);
      outputStream.write(input);
    }
  }

  /**
   * Reads data from HTTP connection.
   *
   * @param <T> class of object to make
   * @param connection http connection
   * @param type request types
   * @return <T> Object instance
   * @throws IOException if reading fails.
   */
  private <T> T readData(HttpURLConnection connection, Class<T> type) throws IOException {
    Reader reader = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8);
    try (BufferedReader bufferedReader = new BufferedReader(reader)) {
      return mapper.readValue(bufferedReader, type);
    }
  }

  /**
   * Opens a HTTP conncetion to URL, using supplied method.
   *
   * @param url url to open connection with
   * @param method http method
   * @return {@Link java.net.HttpURLConnection}
   * @throws IOException if an I/O exception occurs
   */
  private HttpURLConnection openConnection(URL url, String method) throws IOException {
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod(method);
    return connection;
  }

  /**
   * Closes the supplied HTTP connection.
   *
   * @param connection connection to close
   * @return @return an {@link Optional}&lt;{@link Integer}&gt;, HTTP response code.
   * @throws IOException if I/O exception occurs
   */
  private Optional<Integer> closeConnection(HttpURLConnection connection) throws IOException {
    try {
      int status = connection.getResponseCode();
      if (status == HttpURLConnection.HTTP_OK || status == HttpURLConnection.HTTP_NO_CONTENT) {
        return Optional.empty();
      }
      return Optional.of(status);
    } finally {
      connection.disconnect();
    }
  }
}
