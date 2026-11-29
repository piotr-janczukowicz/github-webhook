package io.github.piotr_janczukowicz.github.webhook.label;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LabelCatalogFixturesTest {

    @Test
    void webhookArchivedLabel_shouldEqualItsBuilderCopy() {
        final GitHubWebhookArchivedLabel fixture = LabelCatalogFixtures.webhookArchivedLabel();

        assertThat(GitHubWebhookArchivedLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookLabelArchivedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabelArchivedEvent fixture = LabelCatalogFixtures.webhookLabelArchivedEvent();

        assertThat(GitHubWebhookLabelArchivedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLabelCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabelCreatedEvent fixture = LabelCatalogFixtures.webhookLabelCreatedEvent();

        assertThat(GitHubWebhookLabelCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLabelDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabelDeletedEvent fixture = LabelCatalogFixtures.webhookLabelDeletedEvent();

        assertThat(GitHubWebhookLabelDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLabelEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabelEditedChanges fixture = LabelCatalogFixtures.webhookLabelEditedChanges();

        assertThat(GitHubWebhookLabelEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLabelEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabelEditedEvent fixture = LabelCatalogFixtures.webhookLabelEditedEvent();

        assertThat(GitHubWebhookLabelEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookLabelUnarchivedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookLabelUnarchivedEvent fixture = LabelCatalogFixtures.webhookLabelUnarchivedEvent();

        assertThat(GitHubWebhookLabelUnarchivedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
