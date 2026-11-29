package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookNpmMetadataRepositoryMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookNpmMetadataRepository decoded =
                decode("webhook-npm-metadata-repository-as-unknown.json", GitHubWebhookNpmMetadataRepository.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookNpmMetadataRepositoryUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-npm-metadata-repository-as-unknown.json", GitHubWebhookNpmMetadataRepository.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-npm-metadata-repository-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookNpmMetadataRepositoryUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-npm-metadata-repository-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookNpmMetadataRepository> items) {}
}
