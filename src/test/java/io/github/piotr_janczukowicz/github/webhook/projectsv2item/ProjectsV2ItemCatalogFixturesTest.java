package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsV2ItemCatalogFixturesTest {

    @Test
    void webhookProjectsV2Item_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2Item fixture = ProjectsV2ItemCatalogFixtures.webhookProjectsV2Item();

        assertThat(GitHubWebhookProjectsV2ItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemArchivedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemArchivedChanges fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemArchivedChanges();

        assertThat(GitHubWebhookProjectsV2ItemArchivedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemArchivedChangesArchivedAt_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemArchivedChangesArchivedAt();

        assertThat(GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemArchivedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemArchivedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemArchivedEvent();

        assertThat(GitHubWebhookProjectsV2ItemArchivedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemConvertedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemConvertedChanges fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemConvertedChanges();

        assertThat(GitHubWebhookProjectsV2ItemConvertedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemConvertedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemConvertedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemConvertedEvent();

        assertThat(GitHubWebhookProjectsV2ItemConvertedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemCreatedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemCreatedEvent();

        assertThat(GitHubWebhookProjectsV2ItemCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemDeletedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemDeletedEvent();

        assertThat(GitHubWebhookProjectsV2ItemDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemEditedChangesBody_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemEditedChangesBody fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedChangesBody();

        assertThat(GitHubWebhookProjectsV2ItemEditedChangesBodyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemEditedChangesFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValue fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedChangesFieldValue();

        assertThat(GitHubWebhookProjectsV2ItemEditedChangesFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemEditedChangesFieldValueValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemEditedChangesFieldValueValue fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedChangesFieldValueValue();

        assertThat(GitHubWebhookProjectsV2ItemEditedChangesFieldValueValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemEditedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemEditedEvent();

        assertThat(GitHubWebhookProjectsV2ItemEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemReorderedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemReorderedChanges fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemReorderedChanges();

        assertThat(GitHubWebhookProjectsV2ItemReorderedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemReorderedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemReorderedEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemReorderedEvent();

        assertThat(GitHubWebhookProjectsV2ItemReorderedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2ItemRestoredEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2ItemRestoredEvent fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2ItemRestoredEvent();

        assertThat(GitHubWebhookProjectsV2ItemRestoredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2IterationSetting_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2IterationSetting fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2IterationSetting();

        assertThat(GitHubWebhookProjectsV2IterationSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookProjectsV2SingleSelectOption_shouldEqualItsBuilderCopy() {
        final GitHubWebhookProjectsV2SingleSelectOption fixture =
                ProjectsV2ItemCatalogFixtures.webhookProjectsV2SingleSelectOption();

        assertThat(GitHubWebhookProjectsV2SingleSelectOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
