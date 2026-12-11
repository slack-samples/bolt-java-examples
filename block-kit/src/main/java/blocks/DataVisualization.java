package blocks;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.DataVisualizationAxisConfig;
import com.slack.api.model.block.DataVisualizationBlock;
import com.slack.api.model.block.DataVisualizationChart;
import com.slack.api.model.block.DataVisualizationDataPoint;
import com.slack.api.model.block.DataVisualizationSegment;
import com.slack.api.model.block.DataVisualizationSeries;
import java.util.List;

/**
 * Displays data visually in pie, bar, area, or line chart formats.
 * {@link https://docs.slack.dev/reference/block-kit/blocks/data-visualization-block/}
 */
public class DataVisualization {
    /**
     * A sample pie chart payload.
     */
    public static DataVisualizationBlock example01() {
        DataVisualizationBlock block = Blocks.dataVisualization(d -> d.title("My Favorite Candy Bars")
                .chart(DataVisualizationChart.builder()
                        .type("pie")
                        .segments(List.of(
                                DataVisualizationSegment.builder()
                                        .label("Kit Kat")
                                        .value(45.0)
                                        .build(),
                                DataVisualizationSegment.builder()
                                        .label("Twix")
                                        .value(28.0)
                                        .build(),
                                DataVisualizationSegment.builder()
                                        .label("Crunch")
                                        .value(18.0)
                                        .build(),
                                DataVisualizationSegment.builder()
                                        .label("Milky Way")
                                        .value(9.0)
                                        .build()))
                        .build()));
        return block;
    }

    /**
     * A sample bar chart payload.
     */
    public static DataVisualizationBlock example02() {
        DataVisualizationBlock block = Blocks.dataVisualization(d -> d.title(
                        "My Favorite Pies by Percentage of Tastiness")
                .chart(DataVisualizationChart.builder()
                        .type("bar")
                        .series(List.of(DataVisualizationSeries.builder()
                                .name("Pies")
                                .data(List.of(
                                        DataVisualizationDataPoint.builder()
                                                .label("Strawberry Rhubarb")
                                                .value(85.0)
                                                .build(),
                                        DataVisualizationDataPoint.builder()
                                                .label("Pumpkin")
                                                .value(70.0)
                                                .build(),
                                        DataVisualizationDataPoint.builder()
                                                .label("Lemon Meringue")
                                                .value(72.0)
                                                .build(),
                                        DataVisualizationDataPoint.builder()
                                                .label("Blueberry")
                                                .value(90.0)
                                                .build(),
                                        DataVisualizationDataPoint.builder()
                                                .label("Key Lime")
                                                .value(56.0)
                                                .build()))
                                .build()))
                        .axisConfig(DataVisualizationAxisConfig.builder()
                                .categories(List.of(
                                        "Strawberry Rhubarb", "Pumpkin", "Lemon Meringue", "Blueberry", "Key Lime"))
                                .xLabel("Pies")
                                .yLabel("Percentage of Tastiness")
                                .build())
                        .build()));
        return block;
    }

    /**
     * A sample area chart payload.
     */
    public static DataVisualizationBlock example03() {
        DataVisualizationBlock block = Blocks.dataVisualization(d -> d.title("Daily Active Users")
                .chart(DataVisualizationChart.builder()
                        .type("area")
                        .series(List.of(
                                DataVisualizationSeries.builder()
                                        .name("Pied Piper Free Tier")
                                        .data(List.of(
                                                DataVisualizationDataPoint.builder()
                                                        .label("Mon")
                                                        .value(12000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Tues")
                                                        .value(13500.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Wed")
                                                        .value(15200.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Thurs")
                                                        .value(14800.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Fri")
                                                        .value(16400.0)
                                                        .build()))
                                        .build(),
                                DataVisualizationSeries.builder()
                                        .name("Pied Piper Paid Tier")
                                        .data(List.of(
                                                DataVisualizationDataPoint.builder()
                                                        .label("Mon")
                                                        .value(4500.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Tues")
                                                        .value(4800.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Wed")
                                                        .value(5100.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Thurs")
                                                        .value(5600.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Fri")
                                                        .value(6200.0)
                                                        .build()))
                                        .build()))
                        .axisConfig(DataVisualizationAxisConfig.builder()
                                .categories(List.of("Mon", "Tues", "Wed", "Thurs", "Fri"))
                                .xLabel("Day")
                                .yLabel("Users")
                                .build())
                        .build()));
        return block;
    }

    /**
     * A sample line chart payload.
     */
    public static DataVisualizationBlock example04() {
        DataVisualizationBlock block = Blocks.dataVisualization(d -> d.title("Weekly Paper Sales")
                .chart(DataVisualizationChart.builder()
                        .type("line")
                        .series(List.of(
                                DataVisualizationSeries.builder()
                                        .name("Dunder Mifflin Infinity Website")
                                        .data(List.of(
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 1")
                                                        .value(32000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 2")
                                                        .value(35000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 3")
                                                        .value(29000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 4")
                                                        .value(41000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 5")
                                                        .value(45000.0)
                                                        .build()))
                                        .build(),
                                DataVisualizationSeries.builder()
                                        .name("Dunder Mifflin In-store")
                                        .data(List.of(
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 1")
                                                        .value(32000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 2")
                                                        .value(35000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 3")
                                                        .value(29000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 4")
                                                        .value(41000.0)
                                                        .build(),
                                                DataVisualizationDataPoint.builder()
                                                        .label("Week 5")
                                                        .value(45000.0)
                                                        .build()))
                                        .build()))
                        .axisConfig(DataVisualizationAxisConfig.builder()
                                .categories(List.of("Week 1", "Week 2", "Week 3", "Week 4", "Week 5"))
                                .xLabel("Week")
                                .yLabel("Paper Sales (USD)")
                                .build())
                        .build()));
        return block;
    }
}
