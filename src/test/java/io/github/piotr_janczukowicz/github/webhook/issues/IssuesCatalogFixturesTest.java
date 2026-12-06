package io.github.piotr_janczukowicz.github.webhook.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppIsCopied() {
        final GitHubWebhookApp fixture = IssuesCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueIsCopied() {
        final GitHubWebhookIssue fixture = IssuesCatalogFixtures.webhookIssue();

        assertThat(GitHubWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesAssignedEventIsCopied() {
        final GitHubWebhookIssuesAssignedEvent fixture = IssuesCatalogFixtures.webhookIssuesAssignedEvent();

        assertThat(GitHubWebhookIssuesAssignedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesClosedEventIsCopied() {
        final GitHubWebhookIssuesClosedEvent fixture = IssuesCatalogFixtures.webhookIssuesClosedEvent();

        assertThat(GitHubWebhookIssuesClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesClosedIssueIsCopied() {
        final GitHubWebhookIssuesClosedIssue fixture = IssuesCatalogFixtures.webhookIssuesClosedIssue();

        assertThat(GitHubWebhookIssuesClosedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesClosedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesClosedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesClosedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesDeletedEventIsCopied() {
        final GitHubWebhookIssuesDeletedEvent fixture = IssuesCatalogFixtures.webhookIssuesDeletedEvent();

        assertThat(GitHubWebhookIssuesDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesDeletedIssueIsCopied() {
        final GitHubWebhookIssuesDeletedIssue fixture = IssuesCatalogFixtures.webhookIssuesDeletedIssue();

        assertThat(GitHubWebhookIssuesDeletedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesDeletedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesDeletedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesDeletedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesDemilestonedEventIsCopied() {
        final GitHubWebhookIssuesDemilestonedEvent fixture = IssuesCatalogFixtures.webhookIssuesDemilestonedEvent();

        assertThat(GitHubWebhookIssuesDemilestonedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesDemilestonedIssueIsCopied() {
        final GitHubWebhookIssuesDemilestonedIssue fixture = IssuesCatalogFixtures.webhookIssuesDemilestonedIssue();

        assertThat(GitHubWebhookIssuesDemilestonedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesDemilestonedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesDemilestonedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesDemilestonedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesDemilestonedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesEditedEventIsCopied() {
        final GitHubWebhookIssuesEditedEvent fixture = IssuesCatalogFixtures.webhookIssuesEditedEvent();

        assertThat(GitHubWebhookIssuesEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesEditedIssueIsCopied() {
        final GitHubWebhookIssuesEditedIssue fixture = IssuesCatalogFixtures.webhookIssuesEditedIssue();

        assertThat(GitHubWebhookIssuesEditedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesEditedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesEditedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesEditedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesEditedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldAddedChangesIsCopied() {
        final GitHubWebhookIssuesFieldAddedChanges fixture = IssuesCatalogFixtures.webhookIssuesFieldAddedChanges();

        assertThat(GitHubWebhookIssuesFieldAddedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldAddedChangesIssueFieldValueIsCopied() {
        final GitHubWebhookIssuesFieldAddedChangesIssueFieldValue fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedChangesIssueFieldValue();

        assertThat(GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldAddedEventIsCopied() {
        final GitHubWebhookIssuesFieldAddedEvent fixture = IssuesCatalogFixtures.webhookIssuesFieldAddedEvent();

        assertThat(GitHubWebhookIssuesFieldAddedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldAddedIssueFieldIsCopied() {
        final GitHubWebhookIssuesFieldAddedIssueField fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedIssueField();

        assertThat(GitHubWebhookIssuesFieldAddedIssueFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldAddedIssueFieldValueIsCopied() {
        final GitHubWebhookIssuesFieldAddedIssueFieldValue fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedIssueFieldValue();

        assertThat(GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldAddedIssueFieldValueOptionIsCopied() {
        final GitHubWebhookIssuesFieldAddedIssueFieldValueOption fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedIssueFieldValueOption();

        assertThat(GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesFieldRemovedEventIsCopied() {
        final GitHubWebhookIssuesFieldRemovedEvent fixture = IssuesCatalogFixtures.webhookIssuesFieldRemovedEvent();

        assertThat(GitHubWebhookIssuesFieldRemovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLabeledEventIsCopied() {
        final GitHubWebhookIssuesLabeledEvent fixture = IssuesCatalogFixtures.webhookIssuesLabeledEvent();

        assertThat(GitHubWebhookIssuesLabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLabeledIssueIsCopied() {
        final GitHubWebhookIssuesLabeledIssue fixture = IssuesCatalogFixtures.webhookIssuesLabeledIssue();

        assertThat(GitHubWebhookIssuesLabeledIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLabeledIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesLabeledIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesLabeledIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLockedEventIsCopied() {
        final GitHubWebhookIssuesLockedEvent fixture = IssuesCatalogFixtures.webhookIssuesLockedEvent();

        assertThat(GitHubWebhookIssuesLockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLockedIssueIsCopied() {
        final GitHubWebhookIssuesLockedIssue fixture = IssuesCatalogFixtures.webhookIssuesLockedIssue();

        assertThat(GitHubWebhookIssuesLockedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLockedIssueMilestoneIsCopied() {
        final GitHubWebhookIssuesLockedIssueMilestone fixture =
                IssuesCatalogFixtures.webhookIssuesLockedIssueMilestone();

        assertThat(GitHubWebhookIssuesLockedIssueMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesLockedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesLockedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesLockedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesMilestonedEventIsCopied() {
        final GitHubWebhookIssuesMilestonedEvent fixture = IssuesCatalogFixtures.webhookIssuesMilestonedEvent();

        assertThat(GitHubWebhookIssuesMilestonedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesMilestonedIssueIsCopied() {
        final GitHubWebhookIssuesMilestonedIssue fixture = IssuesCatalogFixtures.webhookIssuesMilestonedIssue();

        assertThat(GitHubWebhookIssuesMilestonedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesMilestonedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesMilestonedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesMilestonedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesMilestonedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesOpenedChangesIsCopied() {
        final GitHubWebhookIssuesOpenedChanges fixture = IssuesCatalogFixtures.webhookIssuesOpenedChanges();

        assertThat(GitHubWebhookIssuesOpenedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesOpenedChangesOldIssueIsCopied() {
        final GitHubWebhookIssuesOpenedChangesOldIssue fixture =
                IssuesCatalogFixtures.webhookIssuesOpenedChangesOldIssue();

        assertThat(GitHubWebhookIssuesOpenedChangesOldIssueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesOpenedChangesOldRepositoryIsCopied() {
        final GitHubWebhookIssuesOpenedChangesOldRepository fixture =
                IssuesCatalogFixtures.webhookIssuesOpenedChangesOldRepository();

        assertThat(GitHubWebhookIssuesOpenedChangesOldRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesOpenedEventIsCopied() {
        final GitHubWebhookIssuesOpenedEvent fixture = IssuesCatalogFixtures.webhookIssuesOpenedEvent();

        assertThat(GitHubWebhookIssuesOpenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesOpenedIssueIsCopied() {
        final GitHubWebhookIssuesOpenedIssue fixture = IssuesCatalogFixtures.webhookIssuesOpenedIssue();

        assertThat(GitHubWebhookIssuesOpenedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesPinnedEventIsCopied() {
        final GitHubWebhookIssuesPinnedEvent fixture = IssuesCatalogFixtures.webhookIssuesPinnedEvent();

        assertThat(GitHubWebhookIssuesPinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesPinnedIssueIsCopied() {
        final GitHubWebhookIssuesPinnedIssue fixture = IssuesCatalogFixtures.webhookIssuesPinnedIssue();

        assertThat(GitHubWebhookIssuesPinnedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesReopenedEventIsCopied() {
        final GitHubWebhookIssuesReopenedEvent fixture = IssuesCatalogFixtures.webhookIssuesReopenedEvent();

        assertThat(GitHubWebhookIssuesReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesReopenedIssueIsCopied() {
        final GitHubWebhookIssuesReopenedIssue fixture = IssuesCatalogFixtures.webhookIssuesReopenedIssue();

        assertThat(GitHubWebhookIssuesReopenedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesReopenedIssuePerformedViaGithubAppIsCopied() {
        final GitHubWebhookIssuesReopenedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesReopenedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesStatusChangedChangesIsCopied() {
        final GitHubWebhookIssuesStatusChangedChanges fixture =
                IssuesCatalogFixtures.webhookIssuesStatusChangedChanges();

        assertThat(GitHubWebhookIssuesStatusChangedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesStatusChangedChangesStateIsCopied() {
        final GitHubWebhookIssuesStatusChangedChangesState fixture =
                IssuesCatalogFixtures.webhookIssuesStatusChangedChangesState();

        assertThat(GitHubWebhookIssuesStatusChangedChangesStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesStatusChangedChangesStatusIsCopied() {
        final GitHubWebhookIssuesStatusChangedChangesStatus fixture =
                IssuesCatalogFixtures.webhookIssuesStatusChangedChangesStatus();

        assertThat(GitHubWebhookIssuesStatusChangedChangesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesStatusChangedEventIsCopied() {
        final GitHubWebhookIssuesStatusChangedEvent fixture = IssuesCatalogFixtures.webhookIssuesStatusChangedEvent();

        assertThat(GitHubWebhookIssuesStatusChangedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesTransferredChangesIsCopied() {
        final GitHubWebhookIssuesTransferredChanges fixture = IssuesCatalogFixtures.webhookIssuesTransferredChanges();

        assertThat(GitHubWebhookIssuesTransferredChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesTransferredChangesNewIssueIsCopied() {
        final GitHubWebhookIssuesTransferredChangesNewIssue fixture =
                IssuesCatalogFixtures.webhookIssuesTransferredChangesNewIssue();

        assertThat(GitHubWebhookIssuesTransferredChangesNewIssueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesTransferredChangesNewRepositoryIsCopied() {
        final GitHubWebhookIssuesTransferredChangesNewRepository fixture =
                IssuesCatalogFixtures.webhookIssuesTransferredChangesNewRepository();

        assertThat(GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesTransferredEventIsCopied() {
        final GitHubWebhookIssuesTransferredEvent fixture = IssuesCatalogFixtures.webhookIssuesTransferredEvent();

        assertThat(GitHubWebhookIssuesTransferredEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesTypedEventIsCopied() {
        final GitHubWebhookIssuesTypedEvent fixture = IssuesCatalogFixtures.webhookIssuesTypedEvent();

        assertThat(GitHubWebhookIssuesTypedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesUnassignedEventIsCopied() {
        final GitHubWebhookIssuesUnassignedEvent fixture = IssuesCatalogFixtures.webhookIssuesUnassignedEvent();

        assertThat(GitHubWebhookIssuesUnassignedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesUnlabeledEventIsCopied() {
        final GitHubWebhookIssuesUnlabeledEvent fixture = IssuesCatalogFixtures.webhookIssuesUnlabeledEvent();

        assertThat(GitHubWebhookIssuesUnlabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesUnlockedEventIsCopied() {
        final GitHubWebhookIssuesUnlockedEvent fixture = IssuesCatalogFixtures.webhookIssuesUnlockedEvent();

        assertThat(GitHubWebhookIssuesUnlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesUnlockedIssueIsCopied() {
        final GitHubWebhookIssuesUnlockedIssue fixture = IssuesCatalogFixtures.webhookIssuesUnlockedIssue();

        assertThat(GitHubWebhookIssuesUnlockedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesUnpinnedEventIsCopied() {
        final GitHubWebhookIssuesUnpinnedEvent fixture = IssuesCatalogFixtures.webhookIssuesUnpinnedEvent();

        assertThat(GitHubWebhookIssuesUnpinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssuesUntypedEventIsCopied() {
        final GitHubWebhookIssuesUntypedEvent fixture = IssuesCatalogFixtures.webhookIssuesUntypedEvent();

        assertThat(GitHubWebhookIssuesUntypedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
