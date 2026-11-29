package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookPullRequestRequestedReviewerMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookPullRequestRequestedReviewer decoded = decode(
                "webhook-pull-request-requested-reviewer-unknown.json",
                GitHubWebhookPullRequestRequestedReviewer.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookPullRequestRequestedReviewerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-pull-request-requested-reviewer-unknown.json",
                GitHubWebhookPullRequestRequestedReviewer.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-pull-request-requested-reviewer-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookPullRequestRequestedReviewerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-pull-request-requested-reviewer-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookPullRequestRequestedReviewer> items) {}
}
