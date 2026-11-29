package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueCommentCatalogFixturesTest {

    @Test
    void webhookApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookApp fixture = IssueCommentCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAppPermissions fixture = IssueCommentCatalogFixtures.webhookAppPermissions();

        assertThat(GitHubWebhookAppPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssue fixture = IssueCommentCatalogFixtures.webhookIssue();

        assertThat(GitHubWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueComment fixture = IssueCommentCatalogFixtures.webhookIssueComment();

        assertThat(GitHubWebhookIssueCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentCreatedComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentCreatedComment fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedComment();

        assertThat(GitHubWebhookIssueCommentCreatedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentCreatedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedEvent();

        assertThat(GitHubWebhookIssueCommentCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentCreatedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentCreatedIssue fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedIssue();

        assertThat(GitHubWebhookIssueCommentCreatedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentCreatedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubApp fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentCreatedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentDeletedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentDeletedEvent();

        assertThat(GitHubWebhookIssueCommentDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentDeletedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentDeletedIssue fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentDeletedIssue();

        assertThat(GitHubWebhookIssueCommentDeletedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentEditedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentEditedEvent();

        assertThat(GitHubWebhookIssueCommentEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentEditedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentEditedIssue fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentEditedIssue();

        assertThat(GitHubWebhookIssueCommentEditedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentEditedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentEditedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentPinnedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentPinnedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentPinnedEvent();

        assertThat(GitHubWebhookIssueCommentPinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssueCommentUnpinnedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssueCommentUnpinnedEvent fixture =
                IssueCommentCatalogFixtures.webhookIssueCommentUnpinnedEvent();

        assertThat(GitHubWebhookIssueCommentUnpinnedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
