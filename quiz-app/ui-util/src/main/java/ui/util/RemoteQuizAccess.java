package ui.util;

import core.Quiz;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import tools.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;

public class RemoteQuizAccess {

  private static final String apiURL = "http://localhost:8080/";

  public List<String> getQuizNamesRemote() throws Exception {
    URL url = new URI(apiURL + "quizzes").toURL();
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod("GET");

    int status = connection.getResponseCode();
    if (status != HttpURLConnection.HTTP_OK) {
      throw new RuntimeException("HTTP error code: " + status);
    }

    try (BufferedReader in =
        new BufferedReader(
            new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {

      ObjectMapper mapper = new ObjectMapper();
      List<String> quizNames = mapper.readValue(in, List.class);
      return quizNames;
    } finally {
      connection.disconnect();
    }
  }

  public String getQuizRemote(String fileName) throws Exception {
    
    StringBuilder content = new StringBuilder();
    URL url = new URI(apiURL + "quizzes/" + fileName).toURL();
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    
    int status = connection.getResponseCode();
    if (status != HttpURLConnection.HTTP_OK) {
      throw new RuntimeException("HTTP error code: " + status);
    }
    return content.toString();
  }
  
  public boolean addQuizRemote(Quiz quiz) throws Exception {
      ObjectMapper mapper = new ObjectMapper();
      String json = mapper.writeValueAsString( quiz);
      URL url = new URI(apiURL + "quizzes/" + quiz.getName()).toURL();
      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("PUT");
      connection.setDoOutput(true);

      try (OutputStream outputStream = connection.getOutputStream()) {
          byte[] input = json.getBytes(StandardCharsets.UTF_8);
          outputStream.write(input);
      }
      int status = connection.getResponseCode();
      if (status == HttpURLConnection.HTTP_OK || status == HttpURLConnection.HTTP_NO_CONTENT){
          connection.disconnect();
          return true;
        }
      connection.disconnect();
      return false;
  }
    
  public boolean deleteQuizRemote(String name) throws Exception{
      ObjectMapper mapper = new ObjectMapper();
      String json = mapper.writeValueAsString(name);
      URL url = new URI(apiURL + "quizzes/" + URLEncoder.encode(name, StandardCharsets.UTF_8)).toURL();
      
      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("DELETE");
      connection.setDoOutput(true);

      try (OutputStream outputStream = connection.getOutputStream()) {
          byte[] input = json.getBytes(StandardCharsets.UTF_8);
          outputStream.write(input);
      }

      int status = connection.getResponseCode();
      if (status == HttpURLConnection.HTTP_OK || status == HttpURLConnection.HTTP_NO_CONTENT){
          connection.disconnect();
          System.out.println(status);
          return true;
      }

      connection.disconnect();
      System.out.println(status);
      return false;
  }

  public static void main(String[] args){
    RemoteQuizAccess r = new RemoteQuizAccess();
    try{
      System.out.println(r.deleteQuizRemote("Math Quiz"));
    }
    catch(Exception e){
        e.printStackTrace();
        System.out.println("funkernte");
    }
  }
}
