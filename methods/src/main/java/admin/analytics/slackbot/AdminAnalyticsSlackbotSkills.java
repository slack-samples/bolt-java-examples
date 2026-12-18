package admin.analytics.slackbot;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsRequest;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsResponse;
import java.io.IOException;

public class AdminAnalyticsSlackbotSkills {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the admin.analytics.slackbot.skills method
        AdminAnalyticsSlackbotSkillsRequest request =
                AdminAnalyticsSlackbotSkillsRequest.builder().date("2026-09-13").build();
        AdminAnalyticsSlackbotSkillsResponse response = methods.adminAnalyticsSlackbotSkills(request);

        // Inspect the response
        System.out.println(response);
    }
}
