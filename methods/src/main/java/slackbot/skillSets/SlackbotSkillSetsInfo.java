package slackbot.skillSets;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsInfoRequest;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsInfoResponse;
import java.io.IOException;

public class SlackbotSkillSetsInfo {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.info method
        SlackbotSkillSetsInfoRequest request =
                SlackbotSkillSetsInfoRequest.builder().skillSetId("F0789IJKL").build();
        SlackbotSkillSetsInfoResponse response = methods.slackbotSkillSetsInfo(request);

        // Inspect the response
        System.out.println(response);
    }
}
