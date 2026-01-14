package com.sap.concur.hca.milenalab.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;

import java.util.Collections;

@Configuration
@Slf4j
public class RestClientConfig {

    @Primary
    @Bean
    public RestClient concurRestClient() {

        RestClient restClient = RestClient.builder()
                //   .requestFactory(new HttpComponentsClientHttpRequestFactory())
                .requestFactory(new JdkClientHttpRequestFactory())
                .messageConverters(converters -> converters.add(0, mappingJackson2HttpMessageConverter()))
                //  .baseUrl(BASE_URI)
                .defaultHeaders(headers -> {
                    headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    // headers.setAcceptLanguageAsLocales(Collections.singletonList(Locale.ENGLISH));
                })
                .defaultStatusHandler(
                        //todo: JV this has to be tested and make sure the error is handled correctly. Also retry mechanism has to be implemented.
                        HttpStatusCode::is4xxClientError,
                        (request, response) -> {
                            log.error("Client Error Status " + response.getStatusCode());
                            log.error("Client Error Body " + new String(response.getBody().readAllBytes()));
                        })
                .build();

        return restClient;

    }
    private MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {

        log.info("Creating JSON message converter");
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();

        ObjectMapper objectMapper = JsonMapper
                .builder()
                .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true)
                .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true)
                .configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .build();

        converter.setObjectMapper(objectMapper);

        return converter;
    }

}