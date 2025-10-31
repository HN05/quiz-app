package ui.util;

import core.Quiz;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import tools.jackson.databind.ObjectMapper;

public class RemoteQuizAccess {

  private static final String quizEndpoint = "quizzes/";
  private final URL baseURL;
  private final ObjectMapper mapper = new ObjectMapper();

  public RemoteQuizAccess() {
    try {
      this.baseURL = new URL("http", "localhost", 8080, "/");
    } catch (MalformedURLException e) {
      throw new IllegalStateException("Error in config for base url");
    }
  }

  private URL getQuizUrl() {
    try {
      return new URL(baseURL, quizEndpoint);
    } catch (MalformedURLException e) {
      throw new IllegalStateException("Error in config for quizzes endpoint");
    }
  }

  private URL getQuizUrl(String name) {
    String sanitizedName = URLEncoder.encode(name, StandardCharsets.UTF_8);
    try {
      return new URL(getQuizUrl(), sanitizedName);
    } catch (MalformedURLException e) {
      throw new IllegalStateException("Failed to construct valid quiz url");
    }
  }

  private void sendData(HttpURLConnection connection, Object data) throws IOException {
    connection.setDoOutput(true);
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
    } finally {
      connection.disconnect();
    }
  }

  public List<String> getQuizNamesRemote() throws IOException {
    URL url = getQuizUrl();
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod("GET");

    int status = connection.getResponseCode();
    if (status != HttpURLConnection.HTTP_OK) {
      throw new RuntimeException("HTTP error code: " + status);
    }

    List<String> quizNames = readData(connection, List.class);
    return quizNames;
  }

  public Quiz getQuizRemote(String quizName) throws IOException {
    URL url = getQuizUrl(quizName);
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();

    int status = connection.getResponseCode();
    if (status != HttpURLConnection.HTTP_OK) {
      throw new RuntimeException("HTTP error code: " + status);
    }

    Quiz quiz = readData(connection, Quiz.class);
    return quiz;
  }

  public boolean addQuizRemote(Quiz quiz) throws IOException {
    URL url = getQuizUrl(quiz.getName());
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod("PUT");

    sendData(connection, quiz);

    int status = connection.getResponseCode();
    connection.disconnect();

    if (status == HttpURLConnection.HTTP_OK || status == HttpURLConnection.HTTP_NO_CONTENT) {
      return true;
    }
    return false;
  }

  public boolean deleteQuizRemote(String quizName) throws IOException {
    URL url = getQuizUrl(quizName);

    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod("DELETE");

    int status = connection.getResponseCode();
    connection.disconnect();

    if (status == HttpURLConnection.HTTP_OK || status == HttpURLConnection.HTTP_NO_CONTENT) {
      System.out.println(status);
      return true;
    }

    System.out.println(status);
    return false;
  }

  public static void main(String[] args) {
    RemoteQuizAccess r = new RemoteQuizAccess();
    try {
      System.out.println(r.deleteQuizRemote("Math Quiz"));
    } catch (Exception e) {
      e.printStackTrace();
      System.out.println("funkernte");
    }
  }
}
