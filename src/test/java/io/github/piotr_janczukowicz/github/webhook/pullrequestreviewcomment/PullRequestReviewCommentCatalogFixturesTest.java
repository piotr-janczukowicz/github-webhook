package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestReviewCommentCatalogFixturesTest {

    @Test
    void webhookPullRequestReviewCommentCreatedComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentCreatedComment fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedComment();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentCreatedEvent fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedEvent();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentCreatedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequest fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentCreatedPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentCreatedPullRequestHeadRepo_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepo fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentCreatedPullRequestHeadRepo();

        assertThat(GitHubWebhookPullRequestReviewCommentCreatedPullRequestHeadRepoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentDeletedEvent fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentDeletedEvent();

        assertThat(GitHubWebhookPullRequestReviewCommentDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentDeletedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentDeletedPullRequest fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentDeletedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentDeletedPullRequestMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestone fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentDeletedPullRequestMilestone();

        assertThat(GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentEditedEvent fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedEvent();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentEditedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequest fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentEditedPullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequestBase fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequestBase();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedPullRequestBaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewCommentEditedPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewCommentEditedPullRequestHead fixture =
                PullRequestReviewCommentCatalogFixtures.webhookPullRequestReviewCommentEditedPullRequestHead();

        assertThat(GitHubWebhookPullRequestReviewCommentEditedPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepository fixture = PullRequestReviewCommentCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
