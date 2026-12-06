package io.github.piotr_janczukowicz.github.webhook.project;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectIsCopied() {
        final GitHubWebhookProject fixture = ProjectCatalogFixtures.webhookProject();

        assertThat(GitHubWebhookProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectClosedEventIsCopied() {
        final GitHubWebhookProjectClosedEvent fixture = ProjectCatalogFixtures.webhookProjectClosedEvent();

        assertThat(GitHubWebhookProjectClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectCreatedEventIsCopied() {
        final GitHubWebhookProjectCreatedEvent fixture = ProjectCatalogFixtures.webhookProjectCreatedEvent();

        assertThat(GitHubWebhookProjectCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectDeletedEventIsCopied() {
        final GitHubWebhookProjectDeletedEvent fixture = ProjectCatalogFixtures.webhookProjectDeletedEvent();

        assertThat(GitHubWebhookProjectDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectEditedChangesIsCopied() {
        final GitHubWebhookProjectEditedChanges fixture = ProjectCatalogFixtures.webhookProjectEditedChanges();

        assertThat(GitHubWebhookProjectEditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectEditedEventIsCopied() {
        final GitHubWebhookProjectEditedEvent fixture = ProjectCatalogFixtures.webhookProjectEditedEvent();

        assertThat(GitHubWebhookProjectEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectReopenedEventIsCopied() {
        final GitHubWebhookProjectReopenedEvent fixture = ProjectCatalogFixtures.webhookProjectReopenedEvent();

        assertThat(GitHubWebhookProjectReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
