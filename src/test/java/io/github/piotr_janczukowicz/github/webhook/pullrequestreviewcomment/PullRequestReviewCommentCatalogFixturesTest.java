package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestReviewCommentCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentCreatedCommentIsCopied() {
        final GitHubWebhookPullRequestReviewCommentCreatedComment fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedComment();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentCreatedEventIsCopied() {
        final GitHubWebhookPullRequestReviewCommentCreatedEvent fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedEvent();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentCreatedPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequest fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentCreatedPullRequestHeadIsCopied() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoIsCopied() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepo fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestHeadRepo();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentDeletedEventIsCopied() {
        final GitHubWebhookPullRequestReviewCommentDeletedEvent fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentDeletedEvent();

        assertThat(GitHubWebhookPullRequestReviewCommentDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentDeletedPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewCommentDeletedPullRequest fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentDeletedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentDeletedPullRequestMilestoneIsCopied() {
        final GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestone fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentDeletedPullRequestMilestone();

        assertThat(GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentEditedEventIsCopied() {
        final GitHubWebhookPullRequestReviewCommentEditedEvent fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedEvent();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentEditedPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequest fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentEditedPullRequestBaseIsCopied() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequestBase fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequestBase();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentEditedPullRequestHeadIsCopied() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequestHead fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitHubWebhookRepository fixture = PullRequestReviewCommentCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
