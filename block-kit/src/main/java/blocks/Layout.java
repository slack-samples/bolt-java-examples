package blocks;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.LayoutGridBlock;
import com.slack.api.model.block.LayoutItem;
import com.slack.api.model.block.LayoutRow;
import com.slack.api.model.block.composition.BlockCompositions;
import com.slack.api.model.block.element.BlockElements;
import java.util.List;

/**
 * Arranges other blocks into a grid of rows and side-by-side items.
 * {@link https://docs.slack.dev/reference/block-kit/blocks/layout-block/}
 */
public class Layout {
    /**
     * An omitted fallback means clients that don't support layout blocks see none of the content, so supply fallback whenever the layout carries information the message can't do without.
     */
    public static LayoutGridBlock example01() {
        LayoutGridBlock block = Blocks.layout(
                l -> l.label("Deal summary for Borant Corp")
                        .rows(List.of(
                                LayoutRow.builder()
                                        .items(List.of(
                                                LayoutItem.builder()
                                                        .block(Blocks.section(
                                                                s -> s.text(BlockCompositions.markdownText(
                                                                        "*Stage*\nNegotiation"))))
                                                        .build(),
                                                LayoutItem.builder()
                                                        .block(Blocks.section(s -> s.text(
                                                                BlockCompositions.markdownText("*Amount*\n$125,000"))))
                                                        .build(),
                                                LayoutItem.builder()
                                                        .block(Blocks.section(s -> s.text(
                                                                BlockCompositions.markdownText("*Close*\n2026-08-15"))))
                                                        .build()))
                                        .build(),
                                LayoutRow.builder()
                                        .items(List.of(LayoutItem.builder()
                                                .block(
                                                        Blocks.section(
                                                                s -> s.text(
                                                                        BlockCompositions.markdownText(
                                                                                "*Next Steps*\nSchedule sponsor meeting and finalize agreement"))))
                                                .build()))
                                        .build(),
                                LayoutRow.builder()
                                        .items(List.of(LayoutItem.builder()
                                                .width("narrow")
                                                .horizontalAlignment("end")
                                                .block(Blocks.actions(a -> a.elements(List.of(
                                                        BlockElements.button(b -> b.text(BlockCompositions.plainText(
                                                                        "View in Salesforce"))
                                                                .style("primary")),
                                                        BlockElements.button(
                                                                b -> b.text(BlockCompositions.plainText("Update Stage"))
                                                                        .style("danger"))))))
                                                .build()))
                                        .build()))
                        .fallback(
                                Blocks.asBlocks(
                                        Blocks.section(
                                                s -> s.text(
                                                        BlockCompositions.markdownText(
                                                                "*Deal summary for Borant Corp*\nStage: Negotiation · Amount: $125,000 · Close: 2026-10-15"))))));
        return block;
    }

    /**
     * A sales agent summarizes a deal with structured side-by-side layout.
     */
    public static LayoutGridBlock example02() {
        LayoutGridBlock block = Blocks.layout(l -> l.blockId("deal_summary_layout")
                .label("Deal summary for Borant Corp")
                .isLabelVisible(true)
                .rows(List.of(
                        LayoutRow.builder()
                                .items(List.of(
                                        LayoutItem.builder()
                                                .block(Blocks.section(s ->
                                                        s.text(BlockCompositions.markdownText("*Stage*\nNegotiation"))))
                                                .build(),
                                        LayoutItem.builder()
                                                .block(Blocks.section(s ->
                                                        s.text(BlockCompositions.markdownText("*Amount*\n$125,000"))))
                                                .build(),
                                        LayoutItem.builder()
                                                .block(Blocks.section(s ->
                                                        s.text(BlockCompositions.markdownText("*Close*\n2026-08-15"))))
                                                .build()))
                                .build(),
                        LayoutRow.builder()
                                .items(List.of(LayoutItem.builder()
                                        .block(Blocks.section(s -> s.text(BlockCompositions.markdownText(
                                                "*Next Steps*\nSchedule sponsor meeting and finalize agreement"))))
                                        .build()))
                                .build(),
                        LayoutRow.builder()
                                .items(List.of(LayoutItem.builder()
                                        .width("narrow")
                                        .horizontalAlignment("end")
                                        .block(Blocks.actions(a -> a.elements(List.of(
                                                BlockElements.button(
                                                        b -> b.text(BlockCompositions.plainText("View in Salesforce"))
                                                                .style("primary")),
                                                BlockElements.button(
                                                        b -> b.text(BlockCompositions.plainText("Update Stage"))
                                                                .style("danger"))))))
                                        .build()))
                                .build())));
        return block;
    }
}
