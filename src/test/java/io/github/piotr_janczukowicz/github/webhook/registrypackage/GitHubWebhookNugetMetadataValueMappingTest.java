package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookNugetMetadataValueMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookNugetMetadataValue decoded =
                decode("webhook-nuget-metadata-value-as-unknown.json", GitHubWebhookNugetMetadataValue.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookNugetMetadataValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-nuget-metadata-value-as-unknown.json", GitHubWebhookNugetMetadataValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-nuget-metadata-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookNugetMetadataValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-nuget-metadata-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookNugetMetadataValue> items) {}
}
