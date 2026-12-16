package slackbot.skillSets;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsListRequest;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsListResponse;
import java.io.IOException;

public class SlackbotSkillSetsList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.list method
        SlackbotSkillSetsListRequest request =
                SlackbotSkillSetsListRequest.builder().filter("owned").build();
        SlackbotSkillSetsListResponse response = methods.slackbotSkillSetsList(request);

        // Inspect the response
        System.out.println(response);
    }
}
