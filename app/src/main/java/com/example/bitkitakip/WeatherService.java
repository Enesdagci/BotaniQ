package com.example.bitkitakip;

import android.util.JsonReader;

import androidx.lifecycle.LifecycleCoroutineScope;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class WeatherService {
    public static String getData(String address) throws IOException{
        HttpURLConnection connection = null;
        try {
            URL url = new URL(address);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);

            int code = connection.getResponseCode();
            if (code != 200) {
                throw new IOException("Sunucu Hatası: " + code);
            }
            StringBuilder sb = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()))) {
                String row;
                while ((row = reader.readLine()) != null) {
                    sb.append(row);
                }
            }
            return sb.toString();
        }finally {
            if (connection != null) connection.disconnect();
        }
    }
    public static String[] parse(String json) throws JSONException {
        JSONObject root = new JSONObject(json);
        JSONObject current = root.getJSONObject("current");
        double temperature = current.optDouble("temperature_2m");
        int code = current.optInt("weather_code", -1);
        return new String[]{String.valueOf(temperature), String.valueOf(code)};
    }
}
