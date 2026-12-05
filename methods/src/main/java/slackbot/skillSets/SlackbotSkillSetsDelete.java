package slackbot.skillSets;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsDeleteRequest;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsDeleteResponse;
import java.io.IOException;

public class SlackbotSkillSetsDelete {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.delete method
        SlackbotSkillSetsDeleteRequest request =
                SlackbotSkillSetsDeleteRequest.builder().skillSetId("F0789IJKL").build();
        SlackbotSkillSetsDeleteResponse response = methods.slackbotSkillSetsDelete(request);

        // Inspect the response
        System.out.println(response);
    }
}
