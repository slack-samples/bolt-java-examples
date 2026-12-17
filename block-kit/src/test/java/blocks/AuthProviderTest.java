package blocks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.AuthProviderBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class AuthProviderTest {
    @Test
    public void testExample01() {
        AuthProviderBlock block = AuthProvider.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "auth_provider",
              "value": "borant",
              "name": {
                "type": "plain_text",
                "text": "Borant"
              },
              "description": {
                "type": "plain_text",
                "text": "Get updates from Borant in Slack."
              },
              "is_connected": true,
              "icon_url": "https://docs.slack.dev/img/logos/parrot.png",
              "disconnect_url": "https://accounts.example.com/disconnect",
              "connected_identity": {
                "type": "plain_text",
                "text": "zev@example.com"
              },
              "connected_context": {
                "type": "plain_text",
                "text": "Borant Corp workspace"
              },
              "accessory": {
                "type": "overflow",
                "action_id": "borant_manage",
                "options": [
                  {
                    "text": {
                      "type": "plain_text",
                      "text": "Switch accounts"
                    },
                    "value": "switch_accounts"
                  }
                ]
              }
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
