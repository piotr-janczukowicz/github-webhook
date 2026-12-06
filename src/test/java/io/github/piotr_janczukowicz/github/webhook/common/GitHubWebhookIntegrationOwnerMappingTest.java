package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookIntegrationOwnerMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookIntegrationOwner decoded =
                decode("webhook-integration-owner-unknown.json", GitHubWebhookIntegrationOwner.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookIntegrationOwnerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-integration-owner-unknown.json", GitHubWebhookIntegrationOwner.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-integration-owner-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookIntegrationOwnerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-integration-owner-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookIntegrationOwner> items) {}
}
