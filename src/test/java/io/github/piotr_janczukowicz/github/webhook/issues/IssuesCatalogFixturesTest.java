package io.github.piotr_janczukowicz.github.webhook.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssuesCatalogFixturesTest {

    @Test
    void webhookApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookApp fixture = IssuesCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssue fixture = IssuesCatalogFixtures.webhookIssue();

        assertThat(GitHubWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookIssuesAssignedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesAssignedEvent fixture = IssuesCatalogFixtures.webhookIssuesAssignedEvent();

        assertThat(GitHubWebhookIssuesAssignedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesClosedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesClosedEvent fixture = IssuesCatalogFixtures.webhookIssuesClosedEvent();

        assertThat(GitHubWebhookIssuesClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesClosedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesClosedIssue fixture = IssuesCatalogFixtures.webhookIssuesClosedIssue();

        assertThat(GitHubWebhookIssuesClosedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesClosedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesClosedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesClosedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesClosedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesDeletedEvent fixture = IssuesCatalogFixtures.webhookIssuesDeletedEvent();

        assertThat(GitHubWebhookIssuesDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesDeletedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesDeletedIssue fixture = IssuesCatalogFixtures.webhookIssuesDeletedIssue();

        assertThat(GitHubWebhookIssuesDeletedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesDeletedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesDeletedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesDeletedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesDemilestonedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesDemilestonedEvent fixture = IssuesCatalogFixtures.webhookIssuesDemilestonedEvent();

        assertThat(GitHubWebhookIssuesDemilestonedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesDemilestonedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesDemilestonedIssue fixture = IssuesCatalogFixtures.webhookIssuesDemilestonedIssue();

        assertThat(GitHubWebhookIssuesDemilestonedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesDemilestonedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesDemilestonedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesDemilestonedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesDemilestonedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesEditedEvent fixture = IssuesCatalogFixtures.webhookIssuesEditedEvent();

        assertThat(GitHubWebhookIssuesEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesEditedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesEditedIssue fixture = IssuesCatalogFixtures.webhookIssuesEditedIssue();

        assertThat(GitHubWebhookIssuesEditedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesEditedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesEditedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesEditedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesEditedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldAddedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldAddedChanges fixture = IssuesCatalogFixtures.webhookIssuesFieldAddedChanges();

        assertThat(GitHubWebhookIssuesFieldAddedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldAddedChangesIssueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldAddedChangesIssueFieldValue fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedChangesIssueFieldValue();

        assertThat(GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldAddedEvent fixture = IssuesCatalogFixtures.webhookIssuesFieldAddedEvent();

        assertThat(GitHubWebhookIssuesFieldAddedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldAddedIssueField_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldAddedIssueField fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedIssueField();

        assertThat(GitHubWebhookIssuesFieldAddedIssueFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldAddedIssueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldAddedIssueFieldValue fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedIssueFieldValue();

        assertThat(GitHubWebhookIssuesFieldAddedIssueFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldAddedIssueFieldValueOption_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldAddedIssueFieldValueOption fixture =
                IssuesCatalogFixtures.webhookIssuesFieldAddedIssueFieldValueOption();

        assertThat(GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesFieldRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesFieldRemovedEvent fixture = IssuesCatalogFixtures.webhookIssuesFieldRemovedEvent();

        assertThat(GitHubWebhookIssuesFieldRemovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLabeledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLabeledEvent fixture = IssuesCatalogFixtures.webhookIssuesLabeledEvent();

        assertThat(GitHubWebhookIssuesLabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLabeledIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLabeledIssue fixture = IssuesCatalogFixtures.webhookIssuesLabeledIssue();

        assertThat(GitHubWebhookIssuesLabeledIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLabeledIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLabeledIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesLabeledIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLockedEvent fixture = IssuesCatalogFixtures.webhookIssuesLockedEvent();

        assertThat(GitHubWebhookIssuesLockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLockedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLockedIssue fixture = IssuesCatalogFixtures.webhookIssuesLockedIssue();

        assertThat(GitHubWebhookIssuesLockedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLockedIssueMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLockedIssueMilestone fixture =
                IssuesCatalogFixtures.webhookIssuesLockedIssueMilestone();

        assertThat(GitHubWebhookIssuesLockedIssueMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesLockedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesLockedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesLockedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesLockedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesMilestonedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesMilestonedEvent fixture = IssuesCatalogFixtures.webhookIssuesMilestonedEvent();

        assertThat(GitHubWebhookIssuesMilestonedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesMilestonedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesMilestonedIssue fixture = IssuesCatalogFixtures.webhookIssuesMilestonedIssue();

        assertThat(GitHubWebhookIssuesMilestonedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesMilestonedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesMilestonedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesMilestonedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesMilestonedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesOpenedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesOpenedChanges fixture = IssuesCatalogFixtures.webhookIssuesOpenedChanges();

        assertThat(GitHubWebhookIssuesOpenedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesOpenedChangesOldIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesOpenedChangesOldIssue fixture =
                IssuesCatalogFixtures.webhookIssuesOpenedChangesOldIssue();

        assertThat(GitHubWebhookIssuesOpenedChangesOldIssueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesOpenedChangesOldRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesOpenedChangesOldRepository fixture =
                IssuesCatalogFixtures.webhookIssuesOpenedChangesOldRepository();

        assertThat(GitHubWebhookIssuesOpenedChangesOldRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesOpenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesOpenedEvent fixture = IssuesCatalogFixtures.webhookIssuesOpenedEvent();

        assertThat(GitHubWebhookIssuesOpenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesOpenedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesOpenedIssue fixture = IssuesCatalogFixtures.webhookIssuesOpenedIssue();

        assertThat(GitHubWebhookIssuesOpenedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesPinnedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesPinnedEvent fixture = IssuesCatalogFixtures.webhookIssuesPinnedEvent();

        assertThat(GitHubWebhookIssuesPinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesPinnedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesPinnedIssue fixture = IssuesCatalogFixtures.webhookIssuesPinnedIssue();

        assertThat(GitHubWebhookIssuesPinnedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesReopenedEvent fixture = IssuesCatalogFixtures.webhookIssuesReopenedEvent();

        assertThat(GitHubWebhookIssuesReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesReopenedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesReopenedIssue fixture = IssuesCatalogFixtures.webhookIssuesReopenedIssue();

        assertThat(GitHubWebhookIssuesReopenedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesReopenedIssuePerformedViaGithubApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesReopenedIssuePerformedViaGithubApp fixture =
                IssuesCatalogFixtures.webhookIssuesReopenedIssuePerformedViaGithubApp();

        assertThat(GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesStatusChangedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesStatusChangedChanges fixture =
                IssuesCatalogFixtures.webhookIssuesStatusChangedChanges();

        assertThat(GitHubWebhookIssuesStatusChangedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesStatusChangedChangesState_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesStatusChangedChangesState fixture =
                IssuesCatalogFixtures.webhookIssuesStatusChangedChangesState();

        assertThat(GitHubWebhookIssuesStatusChangedChangesStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesStatusChangedChangesStatus_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesStatusChangedChangesStatus fixture =
                IssuesCatalogFixtures.webhookIssuesStatusChangedChangesStatus();

        assertThat(GitHubWebhookIssuesStatusChangedChangesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesStatusChangedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesStatusChangedEvent fixture = IssuesCatalogFixtures.webhookIssuesStatusChangedEvent();

        assertThat(GitHubWebhookIssuesStatusChangedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesTransferredChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesTransferredChanges fixture = IssuesCatalogFixtures.webhookIssuesTransferredChanges();

        assertThat(GitHubWebhookIssuesTransferredChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesTransferredChangesNewIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesTransferredChangesNewIssue fixture =
                IssuesCatalogFixtures.webhookIssuesTransferredChangesNewIssue();

        assertThat(GitHubWebhookIssuesTransferredChangesNewIssueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesTransferredChangesNewRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesTransferredChangesNewRepository fixture =
                IssuesCatalogFixtures.webhookIssuesTransferredChangesNewRepository();

        assertThat(GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesTransferredEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesTransferredEvent fixture = IssuesCatalogFixtures.webhookIssuesTransferredEvent();

        assertThat(GitHubWebhookIssuesTransferredEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesTypedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesTypedEvent fixture = IssuesCatalogFixtures.webhookIssuesTypedEvent();

        assertThat(GitHubWebhookIssuesTypedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesUnassignedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesUnassignedEvent fixture = IssuesCatalogFixtures.webhookIssuesUnassignedEvent();

        assertThat(GitHubWebhookIssuesUnassignedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesUnlabeledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesUnlabeledEvent fixture = IssuesCatalogFixtures.webhookIssuesUnlabeledEvent();

        assertThat(GitHubWebhookIssuesUnlabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesUnlockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesUnlockedEvent fixture = IssuesCatalogFixtures.webhookIssuesUnlockedEvent();

        assertThat(GitHubWebhookIssuesUnlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesUnlockedIssue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesUnlockedIssue fixture = IssuesCatalogFixtures.webhookIssuesUnlockedIssue();

        assertThat(GitHubWebhookIssuesUnlockedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesUnpinnedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesUnpinnedEvent fixture = IssuesCatalogFixtures.webhookIssuesUnpinnedEvent();

        assertThat(GitHubWebhookIssuesUnpinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookIssuesUntypedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookIssuesUntypedEvent fixture = IssuesCatalogFixtures.webhookIssuesUntypedEvent();

        assertThat(GitHubWebhookIssuesUntypedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
