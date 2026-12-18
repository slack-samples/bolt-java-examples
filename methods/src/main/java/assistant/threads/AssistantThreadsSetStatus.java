package assistant.threads;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.assistant.threads.AssistantThreadsSetStatusRequest;
import com.slack.api.methods.response.asssistant.threads.AssistantThreadsSetStatusResponse;
import java.io.IOException;

public class AssistantThreadsSetStatus {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the assistant.threads.setStatus method
        AssistantThreadsSetStatusRequest request = AssistantThreadsSetStatusRequest.builder()
                .status("is working on your request...")
                .channelId("D324567865")
                .threadTs("1724264405.531769")
                .build();
        AssistantThreadsSetStatusResponse response = methods.assistantThreadsSetStatus(request);

        // Inspect the response
        System.out.println(response);
    }
}
