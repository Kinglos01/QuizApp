package com.example.quizapp.services;

import com.example.quizapp.models.Question;
import com.example.quizapp.models.TriviaQuestion;
import com.example.quizapp.models.TriviaResponse;
import com.google.gson.Gson;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TriviaService {

    private static final String API_URL = "https://opentdb.com/api.php?amount=10&type=multiple";

    public static List<Question> fetchQuestions() throws Exception {
        URL url = new URL(API_URL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        try (InputStreamReader reader = new InputStreamReader(connection.getInputStream())) {
            Gson gson = new Gson();
            TriviaResponse response = gson.fromJson(reader, TriviaResponse.class);

            List<Question> questions = new ArrayList<>();
            for (TriviaQuestion tq : response.getResults()) {
                List<String> options = new ArrayList<>(tq.getIncorrect_answers());
                options.add(tq.getCorrect_answer());
                Collections.shuffle(options);

                questions.add(new Question(
                        htmlDecode(tq.getQuestion()),
                        htmlDecodeList(options),
                        htmlDecode(tq.getCorrect_answer())
                ));
            }
            return questions;
        }
    }

    private static String htmlDecode(String text) {
        return text.replace("&quot;", "\"")
                .replace("&#039;", "'")
                .replace("&amp;", "&")
                .replace("&eacute;", "é");
    }

    private static List<String> htmlDecodeList(List<String> list) {
        List<String> decoded = new ArrayList<>();
        for (String s : list) decoded.add(htmlDecode(s));
        return decoded;
    }
}
