package com.sap.concur.hca.milenalab.utils;

import com.sap.concur.hca.milenalab.service.AccessTokenService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.ResponseEntity;


@Service
@Slf4j
public class RestClientUtil {

    @Autowired
    private RestClient concurRestClient;

    @Autowired
    AccessTokenService accessTokenService;

    public <T> ResponseEntity fetchDataAsEntity(String uri, Class<T> responseObject) {

        log.debug("Getting data from Concur API for {}", uri);

        ResponseEntity<T> response = concurRestClient.get()
                .uri(uri)
                .headers(headers -> headers.setBearerAuth(accessTokenService.getConcurAccessToken()))
                .retrieve()
                .toEntity(responseObject);

        log.info("fetchDataAsEntity {} " + response.getBody().toString());

        return response;
    }
    public <T> T fetchDataAsObject(String uri, Class<T> genericClass) {
        log.info("RestClientUtil-fetchDataAsObject");

        ResponseEntity<T> responseEntity = fetchDataAsEntity(uri, genericClass);
        return responseEntity.getBody();
    }
}