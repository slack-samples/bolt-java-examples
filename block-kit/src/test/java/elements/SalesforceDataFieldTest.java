package elements;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class SalesforceDataFieldTest {
    @Test
    public void testExample01() {
        RichTextBlock block = SalesforceDataField.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_section",
                  "elements": [
                    {
                      "type": "salesforce_data_field",
                      "salesforce_record_id": "001ABC456DEF789"
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample02() {
        RichTextBlock block = SalesforceDataField.example02();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "rich_text",
              "elements": [
                {
                  "type": "rich_text_section",
                  "elements": [
                    {
                      "type": "text",
                      "text": "Borant renewal "
                    },
                    {
                      "type": "salesforce_data_field",
                      "salesforce_record_id": "006ABC456DEF789",
                      "salesforce_field_label": "Close Date",
                      "salesforce_field_api_name": "CloseDate",
                      "salesforce_include_field_label": true
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
