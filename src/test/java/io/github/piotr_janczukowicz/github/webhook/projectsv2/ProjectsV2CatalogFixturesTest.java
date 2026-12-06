package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsV2CatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ClosedEventIsCopied() {
        final GitHubWebhookProjectsV2ClosedEvent fixture = ProjectsV2CatalogFixtures.webhookProjectsV2ClosedEvent();

        assertThat(GitHubWebhookProjectsV2ClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2CreatedEventIsCopied() {
        final GitHubWebhookProjectsV2CreatedEvent fixture = ProjectsV2CatalogFixtures.webhookProjectsV2CreatedEvent();

        assertThat(GitHubWebhookProjectsV2CreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2DeletedEventIsCopied() {
        final GitHubWebhookProjectsV2DeletedEvent fixture = ProjectsV2CatalogFixtures.webhookProjectsV2DeletedEvent();

        assertThat(GitHubWebhookProjectsV2DeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2EditedChangesIsCopied() {
        final GitHubWebhookProjectsV2EditedChanges fixture = ProjectsV2CatalogFixtures.webhookProjectsV2EditedChanges();

        assertThat(GitHubWebhookProjectsV2EditedChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2EditedChangesPublicIsCopied() {
        final GitHubWebhookProjectsV2EditedChangesPublic fixture =
                ProjectsV2CatalogFixtures.webhookProjectsV2EditedChangesPublic();

        assertThat(GitHubWebhookProjectsV2EditedChangesPublicBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2EditedEventIsCopied() {
        final GitHubWebhookProjectsV2EditedEvent fixture = ProjectsV2CatalogFixtures.webhookProjectsV2EditedEvent();

        assertThat(GitHubWebhookProjectsV2EditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ProjectIsCopied() {
        final GitHubWebhookProjectsV2Project fixture = ProjectsV2CatalogFixtures.webhookProjectsV2Project();

        assertThat(GitHubWebhookProjectsV2ProjectBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ReopenedEventIsCopied() {
        final GitHubWebhookProjectsV2ReopenedEvent fixture = ProjectsV2CatalogFixtures.webhookProjectsV2ReopenedEvent();

        assertThat(GitHubWebhookProjectsV2ReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
