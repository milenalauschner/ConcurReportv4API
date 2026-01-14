package com.sap.concur.hca.milenalab.service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

import static com.sap.concur.hca.milenalab.utils.Constants.BASE_URI;
import static com.sap.concur.hca.milenalab.utils.Constants.OAUTH_TOKEN_URI;

// This class is used only on the local environment. Also it requires the application-default.properties file to be present in the resources folder.
// Define the following properties in the application-default.properties file:CLIENT_ID, CLIENT_SECRET, REFRESH_TOKEN.
@Service
@Slf4j
@Profile("!cloud")

public class OauthTokenService implements AccessTokenService {

    @Value("${CLIENT_ID:}")
    private String clientId;
    @Value("${CLIENT_SECRET:}")
    private String clientSecret;
    @Value("${REFRESH_TOKEN:}")
    private String refreshToken;

// Check if credentials are being correctly populated
    @PostConstruct
    public void logClientId() {
        System.out.println("CLIENT_ID populated? " + (!clientId.isBlank()));
        System.out.println("CLIENT_SECRET populated? " + (!clientSecret.isBlank()));
        System.out.println("REFRESH_TOKEN populated? " + (!refreshToken.isBlank()));
        System.out.println("CLIENT_ID value: [" + clientId + "]");
    }

    public String getConcurAccessToken() {
// getConcurAccessToken() method will return a String accessToken
        String uri = BASE_URI + OAUTH_TOKEN_URI;
        RestClient restClient = RestClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .build();

        String requestBody = String.format("grant_type=refresh_token&client_id=%s&client_secret=%s&refresh_token=%s",
                clientId, clientSecret, refreshToken);

// Send the POST request and parse the response
        Map<String, Object> response = restClient.post()
                .uri(uri)
                .body(requestBody)
                .retrieve()
                .body(Map.class);

        // Extract the new access token
        String accessToken = (String) response.get("access_token");
        log.info("New Oauth Access Token: " + accessToken);


        return accessToken;
    }
}