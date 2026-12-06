package io.github.piotr_janczukowicz.github.webhook.milestone;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MilestoneCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneClosedEventIsCopied() {
        final GitHubWebhookMilestoneClosedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneClosedEvent();

        assertThat(GitHubWebhookMilestoneClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneCreatedEventIsCopied() {
        final GitHubWebhookMilestoneCreatedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneCreatedEvent();

        assertThat(GitHubWebhookMilestoneCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneDeletedEventIsCopied() {
        final GitHubWebhookMilestoneDeletedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneDeletedEvent();

        assertThat(GitHubWebhookMilestoneDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneEditedChangesIsCopied() {
        final GitHubWebhookMilestoneEditedChanges fixture = MilestoneCatalogFixtures.webhookMilestoneEditedChanges();

        assertThat(GitHubWebhookMilestoneEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneEditedEventIsCopied() {
        final GitHubWebhookMilestoneEditedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneEditedEvent();

        assertThat(GitHubWebhookMilestoneEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneOpenedEventIsCopied() {
        final GitHubWebhookMilestoneOpenedEvent fixture = MilestoneCatalogFixtures.webhookMilestoneOpenedEvent();

        assertThat(GitHubWebhookMilestoneOpenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneOpenedMilestoneIsCopied() {
        final GitHubWebhookMilestoneOpenedMilestone fixture =
                MilestoneCatalogFixtures.webhookMilestoneOpenedMilestone();

        assertThat(GitHubWebhookMilestoneOpenedMilestoneBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
