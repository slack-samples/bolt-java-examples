package slackbot.skillSets.items;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.items.SlackbotSkillSetsItemsRemoveRequest;
import com.slack.api.methods.response.slackbot.skill_sets.items.SlackbotSkillSetsItemsRemoveResponse;
import java.io.IOException;
import java.util.Arrays;

public class SlackbotSkillSetsItemsRemove {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.items.remove method
        SlackbotSkillSetsItemsRemoveRequest request = SlackbotSkillSetsItemsRemoveRequest.builder()
                .skillSetId("F0789IJKL")
                .skillIds(Arrays.asList("F0123ABCD", "F0456EFGH"))
                .build();
        SlackbotSkillSetsItemsRemoveResponse response = methods.slackbotSkillSetsItemsRemove(request);

        // Inspect the response
        System.out.println(response);
    }
}
