package slackbot.traces;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.traces.SlackbotTracesListRequest;
import com.slack.api.methods.response.slackbot.traces.SlackbotTracesListResponse;
import java.io.IOException;

public class SlackbotTracesList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.traces.list method
        long day = 24 * 60 * 60;
        long until = System.currentTimeMillis() / 1000 - day;
        SlackbotTracesListRequest request = SlackbotTracesListRequest.builder()
                .since(until - 7 * day)
                .until(until)
                .build();
        SlackbotTracesListResponse response = methods.slackbotTracesList(request);

        // Inspect the response
        System.out.println(response);
    }
}
