package io.github.piotr_janczukowicz.github.webhook.milestone;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MilestoneCatalogFixturesTest {

    @Test
    void webhookMilestoneClosedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneClosedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneClosedEvent();

        assertThat(GitHubWebhookMilestoneClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestoneCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneCreatedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneCreatedEvent();

        assertThat(GitHubWebhookMilestoneCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestoneDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneDeletedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneDeletedEvent();

        assertThat(GitHubWebhookMilestoneDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestoneEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneEditedChanges fixture = MilestoneCatalogFixtures.webhookMilestoneEditedChanges();

        assertThat(GitHubWebhookMilestoneEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestoneEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneEditedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneEditedEvent();

        assertThat(GitHubWebhookMilestoneEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestoneOpenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneOpenedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneOpenedEvent();

        assertThat(GitHubWebhookMilestoneOpenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMilestoneOpenedMilestone_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMilestoneOpenedMilestone fixture =
                MilestoneCatalogFixtures.webhookMilestoneOpenedMilestone();

        assertThat(GitHubWebhookMilestoneOpenedMilestoneBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
