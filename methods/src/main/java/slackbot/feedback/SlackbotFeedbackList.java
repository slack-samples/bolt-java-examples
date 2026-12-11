package slackbot.feedback;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.feedback.SlackbotFeedbackListRequest;
import com.slack.api.methods.response.slackbot.feedback.SlackbotFeedbackListResponse;
import java.io.IOException;

public class SlackbotFeedbackList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.feedback.list method
        SlackbotFeedbackListRequest request = SlackbotFeedbackListRequest.builder()
                .since(System.currentTimeMillis() / 1000 - 7 * 24 * 60 * 60)
                .until(System.currentTimeMillis() / 1000)
                .build();
        SlackbotFeedbackListResponse response = methods.slackbotFeedbackList(request);

        // Inspect the response
        System.out.println(response);
    }
}
