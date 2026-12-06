package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestReviewThreadCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneIsCopied() {
        final GitHubWebhookMilestone fixture = PullRequestReviewThreadCatalogFixtures.webhookMilestone();

        assertThat(GitHubWebhookMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewCommentIsCopied() {
        final GitHubWebhookPullRequestReviewComment fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewComment();

        assertThat(GitHubWebhookPullRequestReviewCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewThreadResolvedEventIsCopied() {
        final GitHubWebhookPullRequestReviewThreadResolvedEvent fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadResolvedEvent();

        assertThat(GitHubWebhookPullRequestReviewThreadResolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewThreadResolvedThreadIsCopied() {
        final GitHubWebhookPullRequestReviewThreadResolvedThread fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadResolvedThread();

        assertThat(GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewThreadUnresolvedEventIsCopied() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedEvent fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedEvent();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewThreadUnresolvedPullRequestIsCopied() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedPullRequest();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeIsCopied() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullRequestReviewThreadUnresolvedThreadIsCopied() {
        final GitHubWebhookPullRequestReviewThreadUnresolvedThread fixture =
                PullRequestReviewThreadCatalogFixtures.webhookPullRequestReviewThreadUnresolvedThread();

        assertThat(GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitHubWebhookRepository fixture = PullRequestReviewThreadCatalogFixtures.webhookRepository();

        assertThat(GitHubWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestIsCopied() {
        final GitHubWebhookSimplePullRequest fixture =
                PullRequestReviewThreadCatalogFixtures.webhookSimplePullRequest();

        assertThat(GitHubWebhookSimplePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestBaseIsCopied() {
        final GitHubWebhookSimplePullRequestBase fixture =
                PullRequestReviewThreadCatalogFixtures.webhookSimplePullRequestBase();

        assertThat(GitHubWebhookSimplePullRequestBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimplePullRequestHeadIsCopied() {
        final GitHubWebhookSimplePullRequestHead fixture =
                PullRequestReviewThreadCatalogFixtures.webhookSimplePullRequestHead();

        assertThat(GitHubWebhookSimplePullRequestHeadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
