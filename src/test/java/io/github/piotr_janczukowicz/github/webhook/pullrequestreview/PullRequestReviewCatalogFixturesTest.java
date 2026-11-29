package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestReviewCatalogFixturesTest {

    @Test
    void webhookPullRequestReviewDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewDismissedEvent fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewDismissedEvent();

        assertThat(GitHubWebhookPullRequestReviewDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewDismissedReview_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewDismissedReview fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewDismissedReview();

        assertThat(GitHubWebhookPullRequestReviewDismissedReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedEvent fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedEvent();

        assertThat(GitHubWebhookPullRequestReviewEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedPullRequest fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedPullRequestBase fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequestBase();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedPullRequestBaseRepo_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedPullRequestBaseRepo fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequestBaseRepo();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedPullRequestHead fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewEditedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedReview_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedReview fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedReview();

        assertThat(GitHubWebhookPullRequestReviewEditedReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewEditedReviewLinks_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewEditedReviewLinks fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewEditedReviewLinks();

        assertThat(GitHubWebhookPullRequestReviewEditedReviewLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewSubmittedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewSubmittedEvent fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewSubmittedEvent();

        assertThat(GitHubWebhookPullRequestReviewSubmittedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewSubmittedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewSubmittedPullRequest fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewSubmittedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewSubmittedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewSubmittedPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewSubmittedPullRequestHead fixture =
                PullRequestReviewCatalogFixtures.webhookPullRequestReviewSubmittedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewSubmittedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequest fixture = PullRequestReviewCatalogFixtures.webhookSimplePullRequest();

        assertThat(GitHubWebhookSimplePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestBase fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestBase();

        assertThat(GitHubWebhookSimplePullRequestBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestBaseRepo_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestBaseRepo fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestBaseRepo();

        assertThat(GitHubWebhookSimplePullRequestBaseRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestHead fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestHead();

        assertThat(GitHubWebhookSimplePullRequestHeadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestMilestone fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestMilestone();

        assertThat(GitHubWebhookSimplePullRequestMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestRequestedTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestRequestedTeam fixture =
                PullRequestReviewCatalogFixtures.webhookSimplePullRequestRequestedTeam();

        assertThat(GitHubWebhookSimplePullRequestRequestedTeamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
