package ru.kpfu.itis.Kolodeznikova.http;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        HttpClientRequests client = new HttpClientRequests();

        Map<String, String> headers = new HashMap<>();
        Map<String, String> params = new HashMap<>();
        Map<String, String> data = new HashMap<>();

        String url = "http://localhost:8080/Kolodeznikova_400_classwork1-1.0-SNAPSHOT/hello";

        params.put("name", "Sonya");
        String getResponse = client.get(url, headers, params);
        System.out.println(getResponse);

        data.put("message", "method POST");
        String postResponse = client.post(url, headers, data);
        System.out.println(postResponse);

        data.put("message", "method PUT");
        String putResponse = client.put(url, headers, data);
        System.out.println(putResponse);

        String deleteResponse = client.delete(url, headers, new HashMap<>());
        System.out.println(deleteResponse);

        String getAfterDelete = client.get(url, headers, params);
        System.out.println(getAfterDelete);
    }
}
