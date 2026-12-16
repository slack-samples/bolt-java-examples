package elements;

import com.slack.api.model.block.Blocks;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.element.RichTextSectionElement;
import java.util.List;

/**
 * Renders as a Salesforce data field reference.
 * {@link https://docs.slack.dev/reference/block-kit/block-elements/salesforce-data-field-element/}
 */
public class SalesforceDataField {
    /**
     * A rich text block with a Salesforce data field in a section.
     */
    public static RichTextBlock example01() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(RichTextSectionElement.SalesforceDataField.builder()
                        .salesforceRecordId("001ABC456DEF789")
                        .build()))
                .build())));
        return block;
    }

    /**
     * A rich text block with a Salesforce data field that shows its field label.
     */
    public static RichTextBlock example02() {
        RichTextBlock block = Blocks.richText(rt -> rt.elements(List.of(RichTextSectionElement.builder()
                .elements(List.of(
                        RichTextSectionElement.Text.builder()
                                .text("Borant renewal ")
                                .build(),
                        RichTextSectionElement.SalesforceDataField.builder()
                                .salesforceRecordId("006ABC456DEF789")
                                .salesforceFieldLabel("Close Date")
                                .salesforceFieldApiName("CloseDate")
                                .salesforceIncludeFieldLabel(true)
                                .build()))
                .build())));
        return block;
    }
}
