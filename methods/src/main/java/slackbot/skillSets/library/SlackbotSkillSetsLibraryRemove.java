package slackbot.skillSets.library;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.slackbot.skill_sets.library.SlackbotSkillSetsLibraryRemoveRequest;
import com.slack.api.methods.response.slackbot.skill_sets.library.SlackbotSkillSetsLibraryRemoveResponse;
import java.io.IOException;

public class SlackbotSkillSetsLibraryRemove {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the slackbot.skillSets.library.remove method
        SlackbotSkillSetsLibraryRemoveRequest request = SlackbotSkillSetsLibraryRemoveRequest.builder()
                .skillSetId("F0789IJKL")
                .build();
        SlackbotSkillSetsLibraryRemoveResponse response = methods.slackbotSkillSetsLibraryRemove(request);

        // Inspect the response
        System.out.println(response);
    }
}
