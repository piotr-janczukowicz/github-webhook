package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectColumnCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectColumnIsCopied() {
        final GitHubWebhookProjectColumn fixture = ProjectColumnCatalogFixtures.webhookProjectColumn();

        assertThat(GitHubWebhookProjectColumnBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectColumnCreatedEventIsCopied() {
        final GitHubWebhookProjectColumnCreatedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnCreatedEvent();

        assertThat(GitHubWebhookProjectColumnCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectColumnDeletedEventIsCopied() {
        final GitHubWebhookProjectColumnDeletedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnDeletedEvent();

        assertThat(GitHubWebhookProjectColumnDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectColumnEditedChangesIsCopied() {
        final GitHubWebhookProjectColumnEditedChanges fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnEditedChanges();

        assertThat(GitHubWebhookProjectColumnEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectColumnEditedEventIsCopied() {
        final GitHubWebhookProjectColumnEditedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnEditedEvent();

        assertThat(GitHubWebhookProjectColumnEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectColumnMovedEventIsCopied() {
        final GitHubWebhookProjectColumnMovedEvent fixture =
                ProjectColumnCatalogFixtures.webhookProjectColumnMovedEvent();

        assertThat(GitHubWebhookProjectColumnMovedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
