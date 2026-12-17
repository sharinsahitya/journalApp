package net.engineeringdigest.journalApp.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NewsApiService {
    private static final String apiKey = "f1ad4145cb3b4859b8233a80faef76e9";

    private static final String API =        "https://newsapi.org/v2/top-headlines?country=us&category=technology";
//            "https://newsapi.org/v2/top-headlines"
//                    + "?country=us&category=technology";

    @Autowired
    RestTemplate restTemplate;

    public JsonNode getHeadlines(){

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("X-Api-Key", apiKey);

        HttpEntity<Void> request = new HttpEntity<>(httpHeaders);

        ResponseEntity<JsonNode> response =
                restTemplate.exchange(API, HttpMethod.GET,
                        request,JsonNode.class);

        return response.getBody();

    }

}
