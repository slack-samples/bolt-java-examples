package compositions;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.CardBlock;
import com.slack.api.model.block.composition.BlockCompositions;
import com.slack.api.model.block.composition.SlackIconObject;

/**
 * Defines an object containing Slack icon information to be used in a card block.
 * {@link https://docs.slack.dev/reference/block-kit/composition-objects/slack-icon-object/}
 */
public class SlackIcon {
    /**
     * A card block using slack_icon.
     */
    public static CardBlock example01() {
        CardBlock block = Blocks.card(
                c -> c.slackIcon(SlackIconObject.builder().name("rocket").build())
                        .title(BlockCompositions.markdownText("Lumon Industries"))
                        .subtitle(BlockCompositions.markdownText("Committed to work-life balance"))
                        .body(BlockCompositions.markdownText("Please enjoy each card equally.")));
        return block;
    }
}
