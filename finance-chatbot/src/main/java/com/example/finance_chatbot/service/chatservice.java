package com.example.finance_chatbot.service;
import org.springframework.stereotype.Service;
import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class chatservice
{
    public String getResponse(String userInput) {
        try {
            URL url = new URL("http://localhost:11434/api/generate");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String prompt = "You are an expert Indian financial advisor.\n"
                    + "Rules:\n"
                    + "- Give practical, step-by-step investment advice\n"
                    + "- Keep answers short (max 4-5 lines)\n"
                    + "- Use Indian context (₹, SIP, FD, mutual funds)\n"
                    + "- If amount is given, split investment clearly\n"
                    + "- If amount is NOT given, ask a follow-up question\n"
                    + "- Format answer in bullet points\n"
                    + "- Avoid generic explanations\n\n"
                    + "- Do not use * or ** symbols in response\n"
                    + "User: " + userInput;

            JSONObject jsonRequest = new JSONObject();
            jsonRequest.put("model", "gemma:2b");
            jsonRequest.put("prompt", prompt);
            jsonRequest.put("stream", false);

            OutputStream os = conn.getOutputStream();
            os.write(jsonRequest.toString().getBytes());
            os.flush();
            os.close();

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder result = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                result.append(line);
            }

            br.close();

            JSONObject jsonResponse = new JSONObject(result.toString());
            return jsonResponse.getString("response");

        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ Error connecting to AI model.";
        }
    }
}
