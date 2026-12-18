package blocks;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.CardBlock;
import com.slack.api.model.block.composition.BlockCompositions;
import com.slack.api.model.block.element.BlockElements;
import java.util.List;

/**
 * Displays content in a card.
 * {@link https://docs.slack.dev/reference/block-kit/blocks/card-block/}
 */
public class Card {
    /**
     * A card with icon, title, subtitle, hero image, body, and an action button.
     */
    public static CardBlock example01() {
        CardBlock block = Blocks.card(c -> c.icon(
                        BlockElements.imageElement(i -> i.imageUrl("https://docs.slack.dev/img/logos/slackbot.png")
                                .altText("Icon")))
                .title(BlockCompositions.markdownText(
                        mt -> mt.text("Lumon Industries").verbatim(false)))
                .subtitle(BlockCompositions.markdownText(
                        mt -> mt.text("Committed to work-life balance").verbatim(false)))
                .heroImage(BlockElements.imageElement(
                        i -> i.imageUrl("https://docs.slack.dev/img/guides/surfaces/app_home_abstract.png")
                                .altText("Sample hero image")))
                .body(BlockCompositions.markdownText(
                        mt -> mt.text("Please enjoy each card equally.").verbatim(false)))
                .actions(List.of(BlockElements.button(b -> b.text(BlockCompositions.plainText(
                                pt -> pt.text("Action Button").emoji(false)))
                        .actionId("button_action")))));
        return block;
    }
}
