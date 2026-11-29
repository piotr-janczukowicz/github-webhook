package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookCustomPropertyValueValueMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookCustomPropertyValueValue decoded = decode(
                "webhook-custom-property-value-value-as-unknown.json", GitHubWebhookCustomPropertyValueValue.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookCustomPropertyValueValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-custom-property-value-value-as-unknown.json", GitHubWebhookCustomPropertyValueValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-custom-property-value-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookCustomPropertyValueValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-custom-property-value-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookCustomPropertyValueValue> items) {}
}
