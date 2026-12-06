package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningPublicMonitoringAlertCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBaseGistIsCopied() {
        final GitHubWebhookBaseGist fixture = SecretScanningPublicMonitoringAlertCatalogFixtures.webhookBaseGist();

        assertThat(GitHubWebhookBaseGistBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBaseGistFilesIsCopied() {
        final GitHubWebhookBaseGistFiles fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookBaseGistFiles();

        assertThat(GitHubWebhookBaseGistFilesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhook fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhook();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttribution fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhookAttribution();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionActionsLogIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionActionsLog();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionSecretAuthor();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPublicMonitoringAlertWebhookRepositoryIsCopied() {
        final GitHubWebhookPublicMonitoringAlertWebhookRepository fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhookRepository();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningPublicMonitoringAlertCreatedEventIsCopied() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertCreatedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningPublicMonitoringAlertDismissedEventIsCopied() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertDismissedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningPublicMonitoringAlertReopenedEventIsCopied() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertReopenedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecretScanningPublicMonitoringAlertValidatedEventIsCopied() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertValidatedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlIsCopied() {
        final GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionDiscussionBodyDiscussionBodyUrl();

        assertThat(GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlIsCopied() {
        final GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionDiscussionCommentDiscussionCommentUrl();

        assertThat(GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlIsCopied() {
        final GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionDiscussionTitleDiscussionTitleUrl();

        assertThat(GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlIsCopied() {
        final GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestBodyPullRequestBodyUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlIsCopied() {
        final GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestCommentPullRequestCommentUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlIsCopied() {
        final GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlIsCopied() {
        final GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestReviewPullRequestReviewUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlIsCopied() {
        final GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestTitlePullRequestTitleUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
