package compositions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.CardBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class SlackIconTest {
    @Test
    public void testExample01() {
        CardBlock block = SlackIcon.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "card",
              "slack_icon": {
                "type": "icon",
                "name": "rocket"
              },
              "title": {
                "type": "mrkdwn",
                "text": "Lumon Industries"
              },
              "subtitle": {
                "type": "mrkdwn",
                "text": "Committed to work-life balance"
              },
              "body": {
                "type": "mrkdwn",
                "text": "Please enjoy each card equally."
              }
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
