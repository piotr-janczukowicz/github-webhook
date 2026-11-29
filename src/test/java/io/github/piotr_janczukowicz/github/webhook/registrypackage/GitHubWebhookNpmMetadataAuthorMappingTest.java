package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookNpmMetadataAuthorMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookNpmMetadataAuthor decoded =
                decode("webhook-npm-metadata-author-as-unknown.json", GitHubWebhookNpmMetadataAuthor.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookNpmMetadataAuthorUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-npm-metadata-author-as-unknown.json", GitHubWebhookNpmMetadataAuthor.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-npm-metadata-author-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookNpmMetadataAuthorUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-npm-metadata-author-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookNpmMetadataAuthor> items) {}
}
