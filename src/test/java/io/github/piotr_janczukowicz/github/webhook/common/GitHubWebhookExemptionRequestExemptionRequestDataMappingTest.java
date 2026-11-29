package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookExemptionRequestExemptionRequestDataMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookExemptionRequestExemptionRequestData decoded = decode(
                "webhook-exemption-request-exemption-request-data-unknown.json",
                GitHubWebhookExemptionRequestExemptionRequestData.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookExemptionRequestExemptionRequestDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-exemption-request-exemption-request-data-unknown.json",
                GitHubWebhookExemptionRequestExemptionRequestData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-exemption-request-exemption-request-data-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookExemptionRequestExemptionRequestDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-exemption-request-exemption-request-data-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookExemptionRequestExemptionRequestData> items) {}
}
