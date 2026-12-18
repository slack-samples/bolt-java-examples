package admin.analytics.channels;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.admin.analytics.channels.AdminAnalyticsChannelsActivityRequest;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsActivityResponse;
import java.io.IOException;
import java.util.Arrays;

public class AdminAnalyticsChannelsActivity {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the admin.analytics.channels.activity method
        AdminAnalyticsChannelsActivityRequest request = AdminAnalyticsChannelsActivityRequest.builder()
                .date("2026-09-30")
                .teamId("T1234567890")
                .privacy("all")
                .channelIds(Arrays.asList("C0123ABCD", "C0456EFGH"))
                .build();
        AdminAnalyticsChannelsActivityResponse response = methods.adminAnalyticsChannelsActivity(request);

        // Inspect the response
        System.out.println(response);
    }
}
