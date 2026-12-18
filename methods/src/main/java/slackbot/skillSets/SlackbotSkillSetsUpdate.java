package slackbot.skillSets;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsUpdateRequest;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsUpdateResponse;
import java.io.IOException;

public class SlackbotSkillSetsUpdate {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.update method
        SlackbotSkillSetsUpdateRequest request = SlackbotSkillSetsUpdateRequest.builder()
                .skillSetId("F0789IJKL")
                .displayName("Sales toolkit")
                .description("Skills for preparing customer calls, writing proposals, and following up on deals.")
                .build();
        SlackbotSkillSetsUpdateResponse response = methods.slackbotSkillSetsUpdate(request);

        // Inspect the response
        System.out.println(response);
    }
}
