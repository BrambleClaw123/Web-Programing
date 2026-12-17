package com.example.util;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import jakarta.mail.MessagingException;

public class MailUtilGmail {

    public static void sendMail(String to, String from,
                                String subject, String body, boolean bodyIsHTML)
            throws MessagingException {

        String apiKey = System.getenv("RESEND_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            throw new MessagingException("Thiếu biến môi trường RESEND_API_KEY trên Render");
        }

        String sender = "onboarding@resend.dev";
        String contentField = bodyIsHTML ? "html" : "text";

        String jsonPayload = "{"
                + "\"from\":\"" + sender + "\","
                + "\"to\":[\"" + escapeJson(to) + "\"],"
                + "\"subject\":\"" + escapeJson(subject) + "\","
                + "\"" + contentField + "\":\"" + escapeJson(body) + "\""
                + "}";

        try {
            String apiUrl = "https://api." + "https://resend.com";
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonPayload.getBytes(StandardCharsets.UTF_8));
            }

            int status = conn.getResponseCode();
            if (status >= 400) {
                throw new MessagingException("Resend API lỗi HTTP " + status);
            }
        } catch (Exception e) {
            throw new MessagingException("Gửi mail thất bại qua Resend: " + e.getMessage(), e);
        }
    }

    private static String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
