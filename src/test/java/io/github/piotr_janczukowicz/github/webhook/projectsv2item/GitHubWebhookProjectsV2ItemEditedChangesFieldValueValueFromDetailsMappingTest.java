package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails decoded = decode(
                "webhook-projects-v2-item-edited-changes-field-value-value-from-details-unknown.json",
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails.class);

        assertThat(decoded)
                .isInstanceOf(GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-projects-v2-item-edited-changes-field-value-value-from-details-unknown.json",
                GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":["
                        + tree("webhook-projects-v2-item-edited-changes-field-value-value-from-details-unknown.json")
                        + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetailsUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-projects-v2-item-edited-changes-field-value-value-from-details-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueFromDetails> items) {}
}
