package io.github.piotr_janczukowicz.github.webhook.label;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LabelCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookArchivedLabelIsCopied() {
        final GitHubWebhookArchivedLabel fixture = LabelCatalogFixtures.webhookArchivedLabel();

        assertThat(GitHubWebhookArchivedLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelArchivedEventIsCopied() {
        final GitHubWebhookLabelArchivedEvent fixture = LabelCatalogFixtures.webhookLabelArchivedEvent();

        assertThat(GitHubWebhookLabelArchivedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelCreatedEventIsCopied() {
        final GitHubWebhookLabelCreatedEvent fixture = LabelCatalogFixtures.webhookLabelCreatedEvent();

        assertThat(GitHubWebhookLabelCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelDeletedEventIsCopied() {
        final GitHubWebhookLabelDeletedEvent fixture = LabelCatalogFixtures.webhookLabelDeletedEvent();

        assertThat(GitHubWebhookLabelDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelEditedChangesIsCopied() {
        final GitHubWebhookLabelEditedChanges fixture = LabelCatalogFixtures.webhookLabelEditedChanges();

        assertThat(GitHubWebhookLabelEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelEditedEventIsCopied() {
        final GitHubWebhookLabelEditedEvent fixture = LabelCatalogFixtures.webhookLabelEditedEvent();

        assertThat(GitHubWebhookLabelEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelUnarchivedEventIsCopied() {
        final GitHubWebhookLabelUnarchivedEvent fixture = LabelCatalogFixtures.webhookLabelUnarchivedEvent();

        assertThat(GitHubWebhookLabelUnarchivedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
