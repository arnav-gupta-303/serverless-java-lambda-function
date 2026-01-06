# Java Lambda Conversion Project

This project is a simple **AWS Lambda function** written in Java that performs sentiment analysis based on an input code.

## How It Works (The Flow)

Here is the step-by-step flow of how the code executes:

### 1. The Trigger (Input)
Everything starts when the Lambda function receives a request (e.g., from a test event or an API call).
**Example Input:**
```json
{
  "emoji_type": 0,
  "message": "I love the park"
}
```

### 2. Data Mapping (`Request.java`)
AWS Lambda automatically converts the incoming JSON into the Java `Request` object.
*   `emoji_type` (0) &rarr; `int emoji_type`
*   `message` ("I love the park") &rarr; `String message`

### 3. The Logic (`Handler.java`)
The `handleRequest` method is executed.
1.  **Extract Data**: Reads `emoji_type` and `message`.
2.  **Log**: Prints values to CloudWatch logs.
3.  **Decision Making**: Checks `emoji_type` to determine the `feeling`:
    *   **0** &rarr; `feeling = "positive"`
    *   **1** &rarr; `feeling = "neutral"`
    *   **Other** &rarr; `feeling = "negative"`
4.  **Prepare Response**: Creates a `Response` object with the original message and the determined feeling.

### 4. The Result (`Response.java`)
The `Response` object is automatically converted back into JSON by AWS Lambda.

**Final Output:**
```json
{
  "message": "I love the park",
  "feeling": "positive"
}
```

---

## Who Calls the Code?

In a standard Java application, you write a `main()` method to start the program. In AWS Lambda, **AWS acts as the "Manager"**.

1.  **You (The Boss)**: You trigger the function (click "Test").
2.  **AWS Lambda (The Manager)**: Receives the trigger and wakes up your code. It looks at the **Handler** setting:
    `com.example.lambda.Handler::handleRequest`
3.  **Your Code (The Worker)**: AWS calls your `handleRequest` method directly.

You do not call the code yourself; AWS calls it for you whenever an event occurs.
