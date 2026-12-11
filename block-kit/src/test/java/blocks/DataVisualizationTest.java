package blocks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.slack.api.model.block.DataVisualizationBlock;
import com.slack.api.util.json.GsonFactory;
import org.junit.jupiter.api.Test;

public class DataVisualizationTest {
    @Test
    public void testExample01() {
        DataVisualizationBlock block = DataVisualization.example01();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "data_visualization",
              "title": "My Favorite Candy Bars",
              "chart": {
                "type": "pie",
                "segments": [
                  {
                    "label": "Kit Kat",
                    "value": 45
                  },
                  {
                    "label": "Twix",
                    "value": 28
                  },
                  {
                    "label": "Crunch",
                    "value": 18
                  },
                  {
                    "label": "Milky Way",
                    "value": 9
                  }
                ]
              }
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample02() {
        DataVisualizationBlock block = DataVisualization.example02();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "data_visualization",
              "title": "My Favorite Pies by Percentage of Tastiness",
              "chart": {
                "type": "bar",
                "series": [
                  {
                    "name": "Pies",
                    "data": [
                      {
                        "label": "Strawberry Rhubarb",
                        "value": 85
                      },
                      {
                        "label": "Pumpkin",
                        "value": 70
                      },
                      {
                        "label": "Lemon Meringue",
                        "value": 72
                      },
                      {
                        "label": "Blueberry",
                        "value": 90
                      },
                      {
                        "label": "Key Lime",
                        "value": 56
                      }
                    ]
                  }
                ],
                "axis_config": {
                  "categories": ["Strawberry Rhubarb", "Pumpkin", "Lemon Meringue", "Blueberry", "Key Lime"],
                  "x_label": "Pies",
                  "y_label": "Percentage of Tastiness"
                }
              }
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample03() {
        DataVisualizationBlock block = DataVisualization.example03();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "data_visualization",
              "title": "Daily Active Users",
              "chart": {
                "type": "area",
                "series": [
                  {
                    "name": "Pied Piper Free Tier",
                    "data": [
                      {
                        "label": "Mon",
                        "value": 12000
                      },
                      {
                        "label": "Tues",
                        "value": 13500
                      },
                      {
                        "label": "Wed",
                        "value": 15200
                      },
                      {
                        "label": "Thurs",
                        "value": 14800
                      },
                      {
                        "label": "Fri",
                        "value": 16400
                      }
                    ]
                  },
                  {
                    "name": "Pied Piper Paid Tier",
                    "data": [
                      {
                        "label": "Mon",
                        "value": 4500
                      },
                      {
                        "label": "Tues",
                        "value": 4800
                      },
                      {
                        "label": "Wed",
                        "value": 5100
                      },
                      {
                        "label": "Thurs",
                        "value": 5600
                      },
                      {
                        "label": "Fri",
                        "value": 6200
                      }
                    ]
                  }
                ],
                "axis_config": {
                  "categories": ["Mon", "Tues", "Wed", "Thurs", "Fri"],
                  "x_label": "Day",
                  "y_label": "Users"
                }
              }
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }

    @Test
    public void testExample04() {
        DataVisualizationBlock block = DataVisualization.example04();
        String actual = GsonFactory.createSnakeCase().toJson(block);
        String expected = """
            {
              "type": "data_visualization",
              "title": "Weekly Paper Sales",
              "chart": {
                "type": "line",
                "series": [
                  {
                    "name": "Dunder Mifflin Infinity Website",
                    "data": [
                      {
                        "label": "Week 1",
                        "value": 32000
                      },
                      {
                        "label": "Week 2",
                        "value": 35000
                      },
                      {
                        "label": "Week 3",
                        "value": 29000
                      },
                      {
                        "label": "Week 4",
                        "value": 41000
                      },
                      {
                        "label": "Week 5",
                        "value": 45000
                      }
                    ]
                  },
                  {
                    "name": "Dunder Mifflin In-store",
                    "data": [
                      {
                        "label": "Week 1",
                        "value": 32000
                      },
                      {
                        "label": "Week 2",
                        "value": 35000
                      },
                      {
                        "label": "Week 3",
                        "value": 29000
                      },
                      {
                        "label": "Week 4",
                        "value": 41000
                      },
                      {
                        "label": "Week 5",
                        "value": 45000
                      }
                    ]
                  }
                ],
                "axis_config": {
                  "categories": ["Week 1", "Week 2", "Week 3", "Week 4", "Week 5"],
                  "x_label": "Week",
                  "y_label": "Paper Sales (USD)"
                }
              }
            }
            """;
        assertEquals(JsonParser.parseString(expected), JsonParser.parseString(actual));
    }
}
