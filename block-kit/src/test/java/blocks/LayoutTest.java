package blocks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.LayoutGridBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class LayoutTest {
    @Test
    public void testExample01() {
        LayoutGridBlock block = Layout.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "layout",
              "label": "Deal summary for Borant Corp",
              "rows": [
                {
                  "items": [
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Stage*\\nNegotiation"
                        }
                      }
                    },
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Amount*\\n$125,000"
                        }
                      }
                    },
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Close*\\n2026-08-15"
                        }
                      }
                    }
                  ]
                },
                {
                  "items": [
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Next Steps*\\nSchedule sponsor meeting and finalize agreement"
                        }
                      }
                    }
                  ]
                },
                {
                  "items": [
                    {
                      "width": "narrow",
                      "horizontal_alignment": "end",
                      "block": {
                        "type": "actions",
                        "elements": [
                          {
                            "type": "button",
                            "text": {
                              "type": "plain_text",
                              "text": "View in Salesforce"
                            },
                            "style": "primary"
                          },
                          {
                            "type": "button",
                            "text": {
                              "type": "plain_text",
                              "text": "Update Stage"
                            },
                            "style": "danger"
                          }
                        ]
                      }
                    }
                  ]
                }
              ],
              "fallback": [
                {
                  "type": "section",
                  "text": {
                    "type": "mrkdwn",
                    "text": "*Deal summary for Borant Corp*\\nStage: Negotiation · Amount: $125,000 · Close: 2026-10-15"
                  }
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample02() {
        LayoutGridBlock block = Layout.example02();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "layout",
              "block_id": "deal_summary_layout",
              "label": "Deal summary for Borant Corp",
              "is_label_visible": true,
              "rows": [
                {
                  "items": [
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Stage*\\nNegotiation"
                        }
                      }
                    },
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Amount*\\n$125,000"
                        }
                      }
                    },
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Close*\\n2026-08-15"
                        }
                      }
                    }
                  ]
                },
                {
                  "items": [
                    {
                      "block": {
                        "type": "section",
                        "text": {
                          "type": "mrkdwn",
                          "text": "*Next Steps*\\nSchedule sponsor meeting and finalize agreement"
                        }
                      }
                    }
                  ]
                },
                {
                  "items": [
                    {
                      "width": "narrow",
                      "horizontal_alignment": "end",
                      "block": {
                        "type": "actions",
                        "elements": [
                          {
                            "type": "button",
                            "text": {
                              "type": "plain_text",
                              "text": "View in Salesforce"
                            },
                            "style": "primary"
                          },
                          {
                            "type": "button",
                            "text": {
                              "type": "plain_text",
                              "text": "Update Stage"
                            },
                            "style": "danger"
                          }
                        ]
                      }
                    }
                  ]
                }
              ]
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
