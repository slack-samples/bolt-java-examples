package blocks;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.CarouselBlock;
import com.slack.api.model.block.composition.BlockCompositions;
import com.slack.api.model.block.element.BlockElements;
import java.util.List;

/**
 * Displays related card blocks in a horizontally-scrolling container.
 * {@link https://docs.slack.dev/reference/block-kit/blocks/carousel-block/}
 */
public class Carousel {
    /**
     * A carousel of cards describing different departments.
     */
    public static CarouselBlock example01() {
        CarouselBlock block = Blocks.carousel(c -> c.elements(List.of(
                Blocks.card(card -> card.blockId("carousel-card-1")
                        .icon(BlockElements.imageElement(
                                i -> i.imageUrl("https://docs.slack.dev/img/logos/slackbot.png")
                                        .altText("Icon")))
                        .title(BlockCompositions.markdownText(
                                mt -> mt.text("MDR").verbatim(false)))
                        .subtitle(BlockCompositions.markdownText(
                                mt -> mt.text("Refining data files").verbatim(false)))
                        .heroImage(BlockElements.imageElement(
                                i -> i.imageUrl("https://docs.slack.dev/img/guides/surfaces/app_home_abstract.png")
                                        .altText("Sample hero image")))
                        .body(BlockCompositions.markdownText(mt ->
                                mt.text("Blue badge required to gain access.").verbatim(false)))
                        .actions(List.of(BlockElements.button(b -> b.text(BlockCompositions.plainText(
                                        pt -> pt.text("Action Button").emoji(false)))
                                .actionId("button_action_1"))))),
                Blocks.card(card -> card.blockId("carousel-card-2")
                        .icon(BlockElements.imageElement(
                                i -> i.imageUrl("https://docs.slack.dev/img/logos/slackbot.png")
                                        .altText("Icon")))
                        .title(BlockCompositions.markdownText(
                                mt -> mt.text("O&D").verbatim(false)))
                        .subtitle(BlockCompositions.markdownText(
                                mt -> mt.text("Storage, maintenance, and rotation of art pieces")
                                        .verbatim(false)))
                        .heroImage(BlockElements.imageElement(
                                i -> i.imageUrl("https://docs.slack.dev/img/guides/messaging/message-abstract.png")
                                        .altText("Sample hero image")))
                        .body(BlockCompositions.markdownText(mt ->
                                mt.text("Green badge required to gain access.").verbatim(false)))
                        .actions(List.of(BlockElements.button(b -> b.text(BlockCompositions.plainText(
                                        pt -> pt.text("Action Button").emoji(false)))
                                .actionId("button_action_2"))))),
                Blocks.card(card -> card.blockId("carousel-card-3")
                        .icon(BlockElements.imageElement(
                                i -> i.imageUrl("https://docs.slack.dev/img/logos/slackbot.png")
                                        .altText("Icon")))
                        .title(BlockCompositions.markdownText(
                                mt -> mt.text("Wellness Center").verbatim(false)))
                        .subtitle(BlockCompositions.markdownText(
                                mt -> mt.text("Wellness sessions").verbatim(false)))
                        .heroImage(BlockElements.imageElement(
                                i -> i.imageUrl("https://docs.slack.dev/img/guides/surfaces/modals/modal-abstract.png")
                                        .altText("Sample hero image")))
                        .body(BlockCompositions.markdownText(
                                mt -> mt.text("Please take a seat in the waiting room until called.")
                                        .verbatim(false)))
                        .actions(List.of(BlockElements.button(b -> b.text(BlockCompositions.plainText(
                                        pt -> pt.text("Action Button").emoji(false)))
                                .actionId("button_action_3"))))))));
        return block;
    }
}
