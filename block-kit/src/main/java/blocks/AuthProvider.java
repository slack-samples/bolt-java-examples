package blocks;

import com.slack.api.model.block.AuthProviderBlock;
import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.composition.BlockCompositions;
import com.slack.api.model.block.composition.OptionObject;
import com.slack.api.model.block.element.BlockElements;
import java.util.List;

/**
 * Displays authentication provider information, including its icon, name, and connection state.
 * {@link https://docs.slack.dev/reference/block-kit/blocks/auth-provider-block/}
 */
public class AuthProvider {
    /**
     * An auth provider block for a connected account.
     */
    public static AuthProviderBlock example01() {
        AuthProviderBlock block = Blocks.authProvider(a -> a.value("borant")
                .name(BlockCompositions.plainText("Borant"))
                .description(BlockCompositions.plainText("Get updates from Borant in Slack."))
                .isConnected(true)
                .iconUrl("https://docs.slack.dev/img/logos/parrot.png")
                .disconnectUrl("https://accounts.example.com/disconnect")
                .connectedIdentity(BlockCompositions.plainText("zev@example.com"))
                .connectedContext(BlockCompositions.plainText("Borant Corp workspace"))
                .accessory(BlockElements.overflowMenu(o -> o.actionId("borant_manage")
                        .options(List.of(OptionObject.builder()
                                .text(BlockCompositions.plainText("Switch accounts"))
                                .value("switch_accounts")
                                .build())))));
        return block;
    }
}
