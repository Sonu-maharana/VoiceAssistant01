package com.voiceassistant.ai;

import java.io.*;
import java.net.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
public class OllamaClient {

    private static final String URL =
            "http://localhost:11434/api/generate";


    public String generate(String prompt) {

        try {

            URL url = new URL(URL);

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );

            connection.setDoOutput(true);


            String json =
                    """
                    {
                      "model": "llama3.2",
                      "prompt": "%s",
                      "stream": false
                    }
                    """.formatted(prompt);


            OutputStream os =
                    connection.getOutputStream();

            os.write(json.getBytes());

            os.flush();


            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()
                            )
                    );


            StringBuilder response =
                    new StringBuilder();


            String line;

            while((line = reader.readLine()) != null) {

                response.append(line);
            }


            reader.close();


            String result =
                    response.toString();

            ObjectMapper mapper = new ObjectMapper();

            JsonNode node = mapper.readTree(result);

            return node.get("response").asText();

        }
        catch(Exception e) {

            e.printStackTrace();

            return "Sorry, local AI is not running.";
        }
    }
}