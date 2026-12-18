package admin.analytics.slackbot;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsRequest;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsResponse;
import java.io.IOException;

public class AdminAnalyticsSlackbotTools {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the admin.analytics.slackbot.tools method
        AdminAnalyticsSlackbotToolsRequest request =
                AdminAnalyticsSlackbotToolsRequest.builder().date("2026-09-13").build();
        AdminAnalyticsSlackbotToolsResponse response = methods.adminAnalyticsSlackbotTools(request);

        // Inspect the response
        System.out.println(response);
    }
}
