package com.example.quizapp.models;

import java.util.List;

public class TriviaResponse {
    private int response_code;
    private List<TriviaQuestion> results;

    public List<TriviaQuestion> getResults() { return results; }
}

