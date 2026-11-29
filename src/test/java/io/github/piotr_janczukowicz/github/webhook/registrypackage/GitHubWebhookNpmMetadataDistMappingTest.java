package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookNpmMetadataDistMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookNpmMetadataDist decoded =
                decode("webhook-npm-metadata-dist-as-unknown.json", GitHubWebhookNpmMetadataDist.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookNpmMetadataDistUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-npm-metadata-dist-as-unknown.json", GitHubWebhookNpmMetadataDist.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-npm-metadata-dist-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookNpmMetadataDistUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-npm-metadata-dist-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookNpmMetadataDist> items) {}
}
