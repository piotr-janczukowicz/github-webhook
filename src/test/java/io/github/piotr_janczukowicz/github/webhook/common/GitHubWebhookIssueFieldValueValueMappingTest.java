package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookIssueFieldValueValueMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookIssueFieldValueValue decoded =
                decode("webhook-issue-field-value-value-as-unknown.json", GitHubWebhookIssueFieldValueValue.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookIssueFieldValueValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-issue-field-value-value-as-unknown.json", GitHubWebhookIssueFieldValueValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-issue-field-value-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookIssueFieldValueValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-issue-field-value-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookIssueFieldValueValue> items) {}
}
