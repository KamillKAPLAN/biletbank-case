package com.kkaplan.bilet_bank.utils;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class WebClientUtil {
	
	private static final WebClient WEB_CLIENT = WebClient.builder().build();
    
    /**
     * Generic POST metodu
     * @param url Hedef adres
     * @param body Gönderilecek veri (XML veya JSON)
     * @param contentType İçerik tipi (ör: MediaType.TEXT_XML)
     * @param responseType Beklenen dönüş tipi (ör: String.class)
     */
    public <T, R> CompletableFuture<R> postAsync(
            String url, 
            T body, 
            MediaType contentType, 
            Function<String, R> parser) {

        return WEB_CLIENT.post()
                .uri(url)
                .contentType(contentType)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .map(parser)
                .toFuture();
    }
}
