package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestReviewThreadCatalogFixturesTest {

    @Test
    void webhookMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestone fixture = PullRequestReviewThreadCatalogFixtures.webhookMilestone();

        assertThat(GitHubWebhookMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewComment fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewComment();

        assertThat(GitHubWebhookPullRequestReviewCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewThreadResolvedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewThreadResolvedEvent fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadResolvedEvent();

        assertThat(GitHubWebhookPullRequestReviewThreadResolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewThreadResolvedThread_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewThreadResolvedThread fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadResolvedThread();

        assertThat(GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewThreadUnresolvedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedEvent fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedEvent();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewThreadUnresolvedPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPullRequestReviewThreadUnresolvedThread_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedThread fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedThread();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepository fixture = PullRequestReviewThreadCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequest fixture =
                PullRequestReviewThreadCatalogFixtures.webhookSimplePullRequest();

        assertThat(GitHubWebhookSimplePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestBase_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestBase fixture =
                PullRequestReviewThreadCatalogFixtures.webhookSimplePullRequestBase();

        assertThat(GitHubWebhookSimplePullRequestBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimplePullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimplePullRequestHead fixture =
                PullRequestReviewThreadCatalogFixtures.webhookSimplePullRequestHead();

        assertThat(GitHubWebhookSimplePullRequestHeadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
