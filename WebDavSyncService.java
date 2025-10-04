package de.ff12.dienstbuch.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.ff12.dienstbuch.config.WebDavProperties;
import de.ff12.dienstbuch.model.DatenWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPut;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.HttpStatus;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class WebDavSyncService {

    private final WebDavProperties properties;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DatenWrapper fetch() throws IOException {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet get = new HttpGet(properties.getUrl());
            get.setHeader("Authorization", basicAuth());

            return client.execute(get, response -> {
                ensure2xx(response);
                if (response.getEntity() == null) return new DatenWrapper();
                return objectMapper.readValue(response.getEntity().getContent(), DatenWrapper.class);
            });
        }
    }

    public void push(DatenWrapper daten) throws IOException {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPut put = new HttpPut(properties.getUrl());
            put.setHeader("Authorization", basicAuth());
            put.setHeader("Content-Type", "application/json");

            String json = objectMapper.writeValueAsString(daten);
            put.setEntity(new StringEntity(json, StandardCharsets.UTF_8));

            client.execute(put, response -> { ensure2xx(response); return null; });
        }
    }

    private String basicAuth() {
        String auth = properties.getUsername() + ":" + properties.getPassword();
        return "Basic " + Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
    }

    private void ensure2xx(ClassicHttpResponse response) throws IOException {
        int code = response.getCode();
        if (code < HttpStatus.SC_SUCCESS || code >= 300) {
            String msg = "HTTP " + code;
            throw new IOException("WebDAV Fehler: " + msg);
        }
    }
}
