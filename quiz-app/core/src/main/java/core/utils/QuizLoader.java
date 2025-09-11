package core.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.Quiz;

import java.io.File;
import java.io.Serializable;
import java.net.URL;

public class QuizLoader {
    ObjectMapper objectMapper = new ObjectMapper();
    URL url;
    public QuizLoader(){
        url = Quiz.class.getResource("questions.json");
    }

    public Quiz Load(){
        return null;
    }
    public void Save(Quiz q){
        try{
            objectMapper.writeValueAsString(new File(url.toURI()), q);

        }
        catch(Exception e){
            
        }
    }
}
