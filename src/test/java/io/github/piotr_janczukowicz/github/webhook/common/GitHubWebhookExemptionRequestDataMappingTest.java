package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookExemptionRequestDataMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookExemptionRequestData decoded =
                decode("webhook-exemption-request-data-unknown.json", GitHubWebhookExemptionRequestData.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookExemptionRequestDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-exemption-request-data-unknown.json", GitHubWebhookExemptionRequestData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-exemption-request-data-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookExemptionRequestDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-exemption-request-data-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookExemptionRequestData> items) {}
}
