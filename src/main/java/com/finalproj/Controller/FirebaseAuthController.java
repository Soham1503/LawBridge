package com.finalproj.Controller;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.function.Consumer;

import org.json.JSONObject;

public class FirebaseAuthController {

  private static final String API_KEY = "AIzaSyD7muVaud_ISr1_mBQ7sP6vjURO_zRfcpo";
  public static String loggedInEmail;

  public static void login(String email, String password, Consumer<Boolean> callback) {
    try {
      String endpoint = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY;
      String payload = String.format(
          "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
          email, password);

      boolean result = sendRequest(endpoint, payload);
      callback.accept(result);
    } catch (Exception e) {
      e.printStackTrace();
      callback.accept(false);
    }
  }

  public static void signup(String email, String password, Consumer<Boolean> callback) {
    try {
      String endpoint = "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY;
      String payload = String.format(
          "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
          email, password);

      boolean result = sendRequest(endpoint, payload);
      callback.accept(result);
    } catch (Exception e) {
      e.printStackTrace();
      callback.accept(false);
    }
  }

  private static boolean sendRequest(String endpoint, String payload) throws Exception {
    URL url = new URL(endpoint);
    HttpURLConnection conn = (HttpURLConnection) url.openConnection();

    conn.setRequestMethod("POST");
    conn.setRequestProperty("Content-Type", "application/json");
    conn.setDoOutput(true);

    try (OutputStream os = conn.getOutputStream()) {
      os.write(payload.getBytes(StandardCharsets.UTF_8));
    }

    int responseCode = conn.getResponseCode();
    Scanner scanner = new Scanner(
        responseCode == 200 ? conn.getInputStream() : conn.getErrorStream());

    StringBuilder response = new StringBuilder();
    while (scanner.hasNext()) {
      response.append(scanner.nextLine());
    }
    scanner.close();

    String jsonResponse = response.toString();

    System.out.println("Firebase Response: " + jsonResponse);

    if(responseCode == 200){
      
      JSONObject jsonObject = new JSONObject(jsonResponse);

      loggedInEmail = jsonObject.getString("email");
      
      System.out.println(loggedInEmail);
      return true;
    }
    return false;
  }
}