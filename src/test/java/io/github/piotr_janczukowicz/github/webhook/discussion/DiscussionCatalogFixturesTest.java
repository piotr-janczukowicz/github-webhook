package io.github.piotr_janczukowicz.github.webhook.discussion;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DiscussionCatalogFixturesTest {

    @Test
    void webhookDiscussionAnsweredAnswer_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionAnsweredAnswer fixture =
                DiscussionCatalogFixtures.webhookDiscussionAnsweredAnswer();

        assertThat(GitHubWebhookDiscussionAnsweredAnswerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionAnsweredEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionAnsweredEvent fixture = DiscussionCatalogFixtures.webhookDiscussionAnsweredEvent();

        assertThat(GitHubWebhookDiscussionAnsweredEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCategoryChangedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCategoryChangedChanges fixture =
                DiscussionCatalogFixtures.webhookDiscussionCategoryChangedChanges();

        assertThat(GitHubWebhookDiscussionCategoryChangedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCategoryChangedChangesCategory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCategoryChangedChangesCategory fixture =
                DiscussionCatalogFixtures.webhookDiscussionCategoryChangedChangesCategory();

        assertThat(GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCategoryChangedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCategoryChangedEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionCategoryChangedEvent();

        assertThat(GitHubWebhookDiscussionCategoryChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionClosedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionClosedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionClosedEvent();

        assertThat(GitHubWebhookDiscussionClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCreatedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionCreatedEvent();

        assertThat(GitHubWebhookDiscussionCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionDeletedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionDeletedEvent();

        assertThat(GitHubWebhookDiscussionDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionEditedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionEditedEvent();

        assertThat(GitHubWebhookDiscussionEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionLabeledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionLabeledEvent fixture = DiscussionCatalogFixtures.webhookDiscussionLabeledEvent();

        assertThat(GitHubWebhookDiscussionLabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionLockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionLockedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionLockedEvent();

        assertThat(GitHubWebhookDiscussionLockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionPinnedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionPinnedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionPinnedEvent();

        assertThat(GitHubWebhookDiscussionPinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionReopenedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionReopenedEvent();

        assertThat(GitHubWebhookDiscussionReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionTransferredChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionTransferredChanges fixture =
                DiscussionCatalogFixtures.webhookDiscussionTransferredChanges();

        assertThat(GitHubWebhookDiscussionTransferredChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionTransferredEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionTransferredEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionTransferredEvent();

        assertThat(GitHubWebhookDiscussionTransferredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionUnansweredEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionUnansweredEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionUnansweredEvent();

        assertThat(GitHubWebhookDiscussionUnansweredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionUnlabeledEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionUnlabeledEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionUnlabeledEvent();

        assertThat(GitHubWebhookDiscussionUnlabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionUnlockedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionUnlockedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionUnlockedEvent();

        assertThat(GitHubWebhookDiscussionUnlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionUnpinnedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionUnpinnedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionUnpinnedEvent();

        assertThat(GitHubWebhookDiscussionUnpinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
