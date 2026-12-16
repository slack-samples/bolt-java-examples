package admin.analytics.channels;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.admin.analytics.channels.AdminAnalyticsChannelsMetadataRequest;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsMetadataResponse;
import java.io.IOException;

public class AdminAnalyticsChannelsMetadata {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the admin.analytics.channels.metadata method
        AdminAnalyticsChannelsMetadataRequest request = AdminAnalyticsChannelsMetadataRequest.builder()
                .teamId("T1234567890")
                .privacy("all")
                .query("launch")
                .build();
        AdminAnalyticsChannelsMetadataResponse response = methods.adminAnalyticsChannelsMetadata(request);

        // Inspect the response
        System.out.println(response);
    }
}
