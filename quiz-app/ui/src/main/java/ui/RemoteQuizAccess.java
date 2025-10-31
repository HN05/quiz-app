package ui;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import core.model.Quiz;

public class RemoteQuizAccess{

    private static final String apiURL = "localhost:8080/api/";

    public String getQuizNamesRemote() throws Exception{

        URL url = new URI(apiURL + "names").toURL();

        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        //Auth, api-key.
        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        connection.disconnect();

        System.out.println(content);//TDDO: parse content string to an array somehow.
        return content.toString();
    }

    public Quiz getQuizRemote(String fileName){
        return null;
    }

    public static void main(String[] args){
        RemoteQuizAccess r = new RemoteQuizAccess();
        try{
            String a = r.getQuizNamesRemote();
            System.out.println(a);
        }
        catch(Exception e){
            System.out.println("funkernte");
        }
    }
}
