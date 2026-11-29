package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningPublicMonitoringAlertCatalogFixturesTest {

    @Test
    void webhookBaseGist_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBaseGist fixture = SecretScanningPublicMonitoringAlertCatalogFixtures.webhookBaseGist();

        assertThat(GitHubWebhookBaseGistBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookBaseGistFiles_shouldEqualItsBuilderCopy() {
        final GitHubWebhookBaseGistFiles fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookBaseGistFiles();

        assertThat(GitHubWebhookBaseGistFilesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhook_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhook fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhook();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttribution_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttribution fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhookAttribution();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionActionsLog_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionActionsLog();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionCommitBlobUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionCommitBlobUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueCommentIssueCommentUrlBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionSecretAuthor_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionSecretAuthor();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrl();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommitCommitUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookPublicMonitoringAlertWebhookRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookPublicMonitoringAlertWebhookRepository fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhookRepository();

        assertThat(GitHubWebhookPublicMonitoringAlertWebhookRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPublicMonitoringAlertCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertCreatedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPublicMonitoringAlertDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertDismissedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPublicMonitoringAlertReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertReopenedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecretScanningPublicMonitoringAlertValidatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEvent fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookSecretScanningPublicMonitoringAlertValidatedEvent();

        assertThat(GitHubWebhookSecretScanningPublicMonitoringAlertValidatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionDiscussionBodyDiscussionBodyUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionDiscussionBodyDiscussionBodyUrl();

        assertThat(GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionDiscussionCommentDiscussionCommentUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionDiscussionCommentDiscussionCommentUrl();

        assertThat(GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionDiscussionTitleDiscussionTitleUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionDiscussionTitleDiscussionTitleUrl();

        assertThat(GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionPullRequestBodyPullRequestBodyUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestBodyPullRequestBodyUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestBodyPullRequestBodyUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionPullRequestCommentPullRequestCommentUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestCommentPullRequestCommentUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestCommentPullRequestCommentUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestReviewCommentPullRequestReviewCommentUrlBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionPullRequestReviewPullRequestReviewUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestReviewPullRequestReviewUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestReviewPullRequestReviewUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWebhookAttributionPullRequestTitlePullRequestTitleUrl_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrl fixture =
                SecretScanningPublicMonitoringAlertCatalogFixtures
                        .webhookWebhookAttributionPullRequestTitlePullRequestTitleUrl();

        assertThat(GitHubWebhookWebhookAttributionPullRequestTitlePullRequestTitleUrlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
