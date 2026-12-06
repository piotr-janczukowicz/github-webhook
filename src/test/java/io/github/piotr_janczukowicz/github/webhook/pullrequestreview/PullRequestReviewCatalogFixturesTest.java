package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestReviewCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewDismissedEventIsCopied() {
        final GitHubWebhookPullRequestReviewDismissedEvent fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewDismissedEvent();

        assertThat(GitHubWebhookPullRequestReviewDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewDismissedReviewIsCopied() {
        final GitHubWebhookPullRequestReviewDismissedReview fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewDismissedReview();

        assertThat(GitHubWebhookPullRequestReviewDismissedReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedEventIsCopied() {
        final GitHubWebhookPullRequestReviewEditedEvent fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedEvent();

        assertThat(GitHubWebhookPullRequestReviewEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewEditedPullRequest fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedPullRequestBaseIsCopied() {
        final GitHubWebhookPullRequestReviewEditedPullRequestBase fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequestBase();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedPullRequestBaseRepoIsCopied() {
        final GitHubWebhookPullRequestReviewEditedPullRequestBaseRepo fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequestBaseRepo();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedPullRequestHeadIsCopied() {
        final GitHubWebhookPullRequestReviewEditedPullRequestHead fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedReviewIsCopied() {
        final GitHubWebhookPullRequestReviewEditedReview fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedReview();

        assertThat(GitHubWebhookPullRequestReviewEditedReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewEditedReviewLinksIsCopied() {
        final GitHubWebhookPullRequestReviewEditedReviewLinks fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedReviewLinks();

        assertThat(GitHubWebhookPullRequestReviewEditedReviewLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewSubmittedEventIsCopied() {
        final GitHubWebhookPullRequestReviewSubmittedEvent fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewSubmittedEvent();

        assertThat(GitHubWebhookPullRequestReviewSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewSubmittedPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewSubmittedPullRequest fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewSubmittedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewSubmittedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewSubmittedPullRequestHeadIsCopied() {
        final GitHubWebhookPullRequestReviewSubmittedPullRequestHead fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewSubmittedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestIsCopied() {
        final GitHubWebhookSimplePullRequest fixture = PullRequestReviewCatalogFixtures.webhookSimplePullRequest();

        assertThat(GitHubWebhookSimplePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestBaseIsCopied() {
        final GitHubWebhookSimplePullRequestBase fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestBase();

        assertThat(GitHubWebhookSimplePullRequestBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestBaseRepoIsCopied() {
        final GitHubWebhookSimplePullRequestBaseRepo fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestBaseRepo();

        assertThat(GitHubWebhookSimplePullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestHeadIsCopied() {
        final GitHubWebhookSimplePullRequestHead fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestHead();

        assertThat(GitHubWebhookSimplePullRequestHeadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestMilestoneIsCopied() {
        final GitHubWebhookSimplePullRequestMilestone fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestMilestone();

        assertThat(GitHubWebhookSimplePullRequestMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestRequestedTeamIsCopied() {
        final GitHubWebhookSimplePullRequestRequestedTeam fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestRequestedTeam();

        assertThat(GitHubWebhookSimplePullRequestRequestedTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
