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

public class RemoteQuizAccess {

  private static final String quizEndpoint = "quizzes";

  private final URI baseURI;
  private final ObjectMapper mapper = new ObjectMapper();

  public RemoteQuizAccess() {
    try {
      this.baseURI = new URI("http://localhost:8080/");
    } catch (URISyntaxException e) {
      throw new IllegalStateException("Error in config for base url");
    }
  }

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

  public Quiz getQuizRemote(String quizName) throws IOException {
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

  public Optional<Integer> addQuizRemote(Quiz quiz) throws IOException {
    Objects.requireNonNull(quiz);

    URL url = getQuizUrl(quiz.getName());
    HttpURLConnection connection = openConnection(url, "PUT");

    sendData(connection, quiz);

    return closeConnection(connection);
  }

  public Optional<Integer> deleteQuizRemote(String quizName) throws IOException {
    Objects.requireNonNull(quizName);

    if (quizName.isEmpty()) {
      throw new IllegalArgumentException("Quiz name can't be empyt in request");
    }

    URL url = getQuizUrl(quizName);

    HttpURLConnection connection = openConnection(url, "DELETE");

    return closeConnection(connection);
  }

  private URL getQuizzesUrl() {
    try {
      return baseURI.resolve(quizEndpoint).toURL();
    } catch (MalformedURLException e) {
      throw new IllegalStateException("Error in config for quizzes endpoint");
    }
  }

  private URL getQuizUrl(String name) {
    String path = baseURI.getPath() + quizEndpoint + "/" + name;
    try {
      URI encoded = new URI(baseURI.getScheme(), baseURI.getAuthority(), path, null, null);
      return encoded.toURL();
    } catch (MalformedURLException | URISyntaxException e) {
      throw new IllegalStateException("Could not generate an url for: " + name);
    }
  }

  private void sendData(HttpURLConnection connection, Object data) throws IOException {
    connection.setDoOutput(true);
    connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
    String json = mapper.writeValueAsString(data);
    try (OutputStream outputStream = connection.getOutputStream()) {
      byte[] input = json.getBytes(StandardCharsets.UTF_8);
      outputStream.write(input);
    }
  }

  private <T> T readData(HttpURLConnection connection, Class<T> type) throws IOException {
    Reader reader = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8);
    try (BufferedReader bufferedReader = new BufferedReader(reader)) {
      return mapper.readValue(bufferedReader, type);
    }
  }

  private HttpURLConnection openConnection(URL url, String method) throws IOException {
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod(method);
    return connection;
  }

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
