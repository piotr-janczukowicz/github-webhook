package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookNpmMetadataBugsMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookNpmMetadataBugs decoded =
                decode("webhook-npm-metadata-bugs-as-unknown.json", GitHubWebhookNpmMetadataBugs.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookNpmMetadataBugsUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-npm-metadata-bugs-as-unknown.json", GitHubWebhookNpmMetadataBugs.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-npm-metadata-bugs-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookNpmMetadataBugsUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-npm-metadata-bugs-as-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookNpmMetadataBugs> items) {}
}
