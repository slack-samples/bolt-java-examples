package todos;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.todos.TodosCreateRequest;
import com.slack.api.methods.response.todos.TodosCreateResponse;
import java.io.IOException;

public class TodosCreate {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the todos.create method
        TodosCreateRequest request = TodosCreateRequest.builder()
                .dateDue(1753142400L)
                .channelId("C0123456789")
                .messageTs("1752969600.000200")
                .build();
        TodosCreateResponse response = methods.todosCreate(request);

        // Inspect the response
        System.out.println(response);
    }
}
