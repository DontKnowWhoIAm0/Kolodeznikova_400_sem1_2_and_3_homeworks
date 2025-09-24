package ru.kpfu.itis.Kolodeznikova.http;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

public class HttpClientRequests implements HttpClient {

    @Override
    public String get(String url, Map<String, String> headers, Map<String, String> params) {
        String fullUrl = url;
        if (!params.isEmpty()) {
            fullUrl += "?";
            for (Map.Entry<String, String> entry : params.entrySet()) {
                fullUrl += entry.getKey() + "=" + entry.getValue() + "&";
            }
            fullUrl = fullUrl.substring(0, fullUrl.length() - 1);
        }

        try {
            URL readyUrl = new URL(fullUrl);
            HttpURLConnection connection = (HttpURLConnection) readyUrl.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Content-Type", "application/json");
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                connection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            String answer = readResponse(connection);

            connection.disconnect();
            return answer;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String post(String url, Map<String, String> headers, Map<String, String> data) {
        return sendRequest(url, headers, data, "POST");
    }

    @Override
    public String put(String url, Map<String, String> headers, Map<String, String> data) {
        return sendRequest(url, headers, data, "PUT");
    }

    @Override
    public String delete(String url, Map<String, String> headers, Map<String, String> data) {
        try {
            URL readyUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) readyUrl.openConnection();
            connection.setRequestMethod("DELETE");
            connection.setRequestProperty("Content-Type", "application/json");
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                connection.setRequestProperty(entry.getKey(), entry.getValue());
            }

            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            String answer = readResponse(connection);

            connection.disconnect();
            return answer;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String sendRequest(String url, Map<String, String> headers, Map<String, String> data, String method) {
        try {
            URL readyUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) readyUrl.openConnection();
            connection.setRequestMethod(method);
            connection.setRequestProperty("Content-Type", "application/json");
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                connection.setRequestProperty(entry.getKey(), entry.getValue());
            }

            connection.setDoOutput(true);

            ObjectMapper mapper = new ObjectMapper();
            String readyData = mapper.writeValueAsString(data);

            try (OutputStream os = connection.getOutputStream()) {
                byte[] byteData = readyData.getBytes();
                os.write(byteData);
            }

            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            String answer = readResponse(connection);

            connection.disconnect();
            return answer;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String readResponse(HttpURLConnection connection) throws IOException {
        if (connection == null) {
            return null;
        }

        int code = connection.getResponseCode();
        BufferedReader reader;

        if (code >= 200 && code <= 299) {
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        } else {
            reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
        }

        StringBuilder content = new StringBuilder();
        String input;
        while ((input = reader.readLine()) != null) {
            content.append(input);
        }

        reader.close();
        return content.toString();
    }
}
