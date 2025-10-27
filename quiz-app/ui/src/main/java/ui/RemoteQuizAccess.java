package ui;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import core.model.Quiz;

public class RemoteQuizAccess{

    private final String apiURL = "localhost:8080/api/";

    public String[] GetQuizNamesRemote() throws Exception{

        URL url = new URI(apiURL + "names").toURL();

        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        //Auth, api-key.
        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        connection.disconnect();

        
        System.out.println(content);//TDDO: parse content string to an array somehow.
        return null;
    }

    public Quiz GetQuizRemote(String fileName){
        return null;
    }

    public static void Main(String[] args){
        RemoteQuizAccess r = new RemoteQuizAccess();
        try{
            var a = r.GetQuizNamesRemote();
            System.out.println(a);
        }
        catch(Exception e){
            System.out.println("funkernte");
        }
    }
}
