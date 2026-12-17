package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    private static final String apiKey = "aa797b9c10df4607838164151261512";

    private static final String API =  "https://api.weatherapi.com/v1/current.json"
            + "?key={key}&q={city}&aqi=no";

    @Autowired
    RestTemplate restTemplate;

    public WeatherResponse getWeather(String city){

//        HttpHeaders httpHeaders = new HttpHeaders();
//        httpHeaders.set("key","value");
//        String requestBody = "{\"userName\":\"vipul\"," +
//                                "\"password\":\"vipul\"}";
//
//        UserDetails user = User.builder().username("vipul").password("Vipul").build();
//
//        HttpEntity<UserDetails> httpEntity = new HttpEntity<>(user,httpHeaders);
//
//        ResponseEntity<WeatherResponse> response =
//                restTemplate.exchange(
//                        API,
//                        HttpMethod.POST,
//                        httpEntity,
//                        WeatherResponse.class,
//                        apiKey,
//                        city
//                );

        ResponseEntity<WeatherResponse> response =
                restTemplate.exchange(
                        API,
                        HttpMethod.GET,
                        null,
                        WeatherResponse.class,
                        apiKey,
                        city
                );
        return response.getBody();
    }

}
