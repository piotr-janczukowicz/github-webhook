package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueCommentCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppIsCopied() {
        final GitHubWebhookApp fixture = IssueCommentCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppPermissionsIsCopied() {
        final GitHubWebhookAppPermissions fixture = IssueCommentCatalogFixtures.webhookAppPermissions();

        assertThat(GitHubWebhookAppPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueIsCopied() {
        final GitHubWebhookIssue fixture = IssueCommentCatalogFixtures.webhookIssue();

        assertThat(GitHubWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentIsCopied() {
        final GitHubWebhookIssueComment fixture = IssueCommentCatalogFixtures.webhookIssueComment();

        assertThat(GitHubWebhookIssueCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentCreatedCommentIsCopied() {
        final GitHubWebhookIssueCommentCreatedComment fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedComment();

        assertThat(GitHubWebhookIssueCommentCreatedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentCreatedEventIsCopied() {
        final GitHubWebhookIssueCommentCreatedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedEvent();

        assertThat(GitHubWebhookIssueCommentCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentCreatedIssueIsCopied() {
        final GitHubWebhookIssueCommentCreatedIssue fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedIssue();

        assertThat(GitHubWebhookIssueCommentCreatedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentCreatedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubApp fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentDeletedEventIsCopied() {
        final GitHubWebhookIssueCommentDeletedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentDeletedEvent();

        assertThat(GitHubWebhookIssueCommentDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentDeletedIssueIsCopied() {
        final GitHubWebhookIssueCommentDeletedIssue fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentDeletedIssue();

        assertThat(GitHubWebhookIssueCommentDeletedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentEditedEventIsCopied() {
        final GitHubWebhookIssueCommentEditedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentEditedEvent();

        assertThat(GitHubWebhookIssueCommentEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentEditedIssueIsCopied() {
        final GitHubWebhookIssueCommentEditedIssue fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentEditedIssue();

        assertThat(GitHubWebhookIssueCommentEditedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentEditedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentEditedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentPinnedEventIsCopied() {
        final GitHubWebhookIssueCommentPinnedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentPinnedEvent();

        assertThat(GitHubWebhookIssueCommentPinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentUnpinnedEventIsCopied() {
        final GitHubWebhookIssueCommentUnpinnedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentUnpinnedEvent();

        assertThat(GitHubWebhookIssueCommentUnpinnedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
