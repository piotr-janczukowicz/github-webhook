package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookNpmMetadataDirectoriesMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookNpmMetadataDirectories decoded =
                decode("webhook-npm-metadata-directories-as-unknown.json", GitHubWebhookNpmMetadataDirectories.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookNpmMetadataDirectoriesUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-npm-metadata-directories-as-unknown.json", GitHubWebhookNpmMetadataDirectories.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-npm-metadata-directories-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookNpmMetadataDirectoriesUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-npm-metadata-directories-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookNpmMetadataDirectories> items) {}
}
