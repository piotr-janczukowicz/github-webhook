package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsV2ItemCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemIsCopied() {
        final GitHubWebhookProjectsV2Item fixture = ProjectsV2ItemCatalogFixtures.webhookProjectsV2Item();

        assertThat(GitHubWebhookProjectsV2ItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemArchivedChangesIsCopied() {
        final GitHubWebhookProjectsV2ItemArchivedChanges fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemArchivedChanges();

        assertThat(GitHubWebhookProjectsV2ItemArchivedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemArchivedChangesArchivedAtIsCopied() {
        final GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemArchivedChangesArchivedAt();

        assertThat(GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemArchivedEventIsCopied() {
        final GitHubWebhookProjectsV2ItemArchivedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemArchivedEvent();

        assertThat(GitHubWebhookProjectsV2ItemArchivedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemConvertedChangesIsCopied() {
        final GitHubWebhookProjectsV2ItemConvertedChanges fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemConvertedChanges();

        assertThat(GitHubWebhookProjectsV2ItemConvertedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemConvertedEventIsCopied() {
        final GitHubWebhookProjectsV2ItemConvertedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemConvertedEvent();

        assertThat(GitHubWebhookProjectsV2ItemConvertedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemCreatedEventIsCopied() {
        final GitHubWebhookProjectsV2ItemCreatedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemCreatedEvent();

        assertThat(GitHubWebhookProjectsV2ItemCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemDeletedEventIsCopied() {
        final GitHubWebhookProjectsV2ItemDeletedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemDeletedEvent();

        assertThat(GitHubWebhookProjectsV2ItemDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemEditedChangesBodyIsCopied() {
        final GitHubWebhookProjectsV2ItemEditedChangesBody fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedChangesBody();

        assertThat(GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemEditedChangesFieldValueIsCopied() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValue fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedChangesFieldValue();

        assertThat(GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemEditedChangesFieldValueValueIsCopied() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedChangesFieldValueValue();

        assertThat(GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemEditedEventIsCopied() {
        final GitHubWebhookProjectsV2ItemEditedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedEvent();

        assertThat(GitHubWebhookProjectsV2ItemEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemReorderedChangesIsCopied() {
        final GitHubWebhookProjectsV2ItemReorderedChanges fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemReorderedChanges();

        assertThat(GitHubWebhookProjectsV2ItemReorderedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemReorderedEventIsCopied() {
        final GitHubWebhookProjectsV2ItemReorderedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemReorderedEvent();

        assertThat(GitHubWebhookProjectsV2ItemReorderedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2ItemRestoredEventIsCopied() {
        final GitHubWebhookProjectsV2ItemRestoredEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemRestoredEvent();

        assertThat(GitHubWebhookProjectsV2ItemRestoredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2IterationSettingIsCopied() {
        final GitHubWebhookProjectsV2IterationSetting fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2IterationSetting();

        assertThat(GitHubWebhookProjectsV2IterationSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectsV2SingleSelectOptionIsCopied() {
        final GitHubWebhookProjectsV2SingleSelectOption fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2SingleSelectOption();

        assertThat(GitHubWebhookProjectsV2SingleSelectOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
