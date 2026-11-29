package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubWebhookSimplePullRequestRequestedReviewerMappingTest extends GitHubWebhookMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubWebhookSimplePullRequestRequestedReviewer decoded = decode(
                "webhook-simple-pull-request-requested-reviewer-unknown.json",
                GitHubWebhookSimplePullRequestRequestedReviewer.class);

        assertThat(decoded).isInstanceOf(GitHubWebhookSimplePullRequestRequestedReviewerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-simple-pull-request-requested-reviewer-unknown.json",
                GitHubWebhookSimplePullRequestRequestedReviewer.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-simple-pull-request-requested-reviewer-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubWebhookSimplePullRequestRequestedReviewerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-simple-pull-request-requested-reviewer-unknown.json"));
    }

    private record ListOf(List<GitHubWebhookSimplePullRequestRequestedReviewer> items) {}
}
