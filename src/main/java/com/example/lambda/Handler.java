package com.example.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class Handler implements RequestHandler<Request, Response> {

    @Override
    public Response handleRequest(Request event, Context context) {
        // Extract values from the event object
        int emojiType = event.getEmoji_type();
        String message = event.getMessage();

        // Print variables to logs (CloudWatch)
        System.out.println(emojiType);
        System.out.println(message);

        String feeling = null;

        // Conditional execution based on emojiType
        if (emojiType == 0) {
            feeling = "positive";
        } else if (emojiType == 1) {
            feeling = "neutral";
        } else {
            feeling = "negative";
        }

        // Create and return the response object
        Response response = new Response();
        response.setMessage(message);
        response.setFeeling(feeling);

        return response;
    }
}
