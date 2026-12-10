package todos;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.todos.TodosListRequest;
import com.slack.api.methods.response.todos.TodosListResponse;
import java.io.IOException;

public class TodosList {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the todos.list method
        TodosListRequest request = TodosListRequest.builder().build();
        TodosListResponse response = methods.todosList(request);

        // Inspect the response
        System.out.println(response);
    }
}
