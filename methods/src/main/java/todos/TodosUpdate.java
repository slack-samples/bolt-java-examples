package todos;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.todos.TodosUpdateRequest;
import com.slack.api.methods.response.todos.TodosUpdateResponse;
import java.io.IOException;

public class TodosUpdate {

    public static void main(String[] args) throws IOException, SlackApiException {
        // Read a token from an environment variable
        String token = System.getenv("SLACK_TOKEN");

        // Initialize
        MethodsClient methods = Slack.getInstance().methods(token);

        // Call the todos.update method
        TodosUpdateRequest request = TodosUpdateRequest.builder()
                .todoId("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo")
                .status("completed")
                .build();
        TodosUpdateResponse response = methods.todosUpdate(request);

        // Inspect the response
        System.out.println(response);
    }
}
