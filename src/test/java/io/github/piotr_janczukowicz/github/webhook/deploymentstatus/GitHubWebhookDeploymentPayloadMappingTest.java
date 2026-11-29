package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookDeploymentPayloadMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookDeploymentPayload decoded =
                decode("webhook-deployment-payload-as-unknown.json", GitHubWebhookDeploymentPayload.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookDeploymentPayloadUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-deployment-payload-as-unknown.json", GitHubWebhookDeploymentPayload.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-deployment-payload-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookDeploymentPayloadUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-deployment-payload-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookDeploymentPayload> items) {}
}
