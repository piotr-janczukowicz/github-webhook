package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookGitHubAppOwnerMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookGitHubAppOwner decoded =
                decode("webhook-git-hub-app-owner-unknown.json", GitHubWebhookGitHubAppOwner.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookGitHubAppOwnerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-git-hub-app-owner-unknown.json", GitHubWebhookGitHubAppOwner.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-git-hub-app-owner-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubWebhookGitHubAppOwnerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-git-hub-app-owner-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookGitHubAppOwner> items) {}
}
