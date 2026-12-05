package slackbot.skillSets;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsCreateRequest;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsCreateResponse;
import java.io.IOException;

public class SlackbotSkillSetsCreate {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.create method
        SlackbotSkillSetsCreateRequest request = SlackbotSkillSetsCreateRequest.builder()
                .displayName("Sales toolkit")
                .description("Skills for preparing customer calls and following up on deals.")
                .build();
        SlackbotSkillSetsCreateResponse response = methods.slackbotSkillSetsCreate(request);

        // Inspect the response
        System.out.println(response);
    }
}
