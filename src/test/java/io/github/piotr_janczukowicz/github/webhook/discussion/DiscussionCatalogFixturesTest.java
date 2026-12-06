package io.github.piotr_janczukowicz.github.webhook.discussion;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DiscussionCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionAnsweredAnswerIsCopied() {
        final GitHubWebhookDiscussionAnsweredAnswer fixture =
                DiscussionCatalogFixtures.webhookDiscussionAnsweredAnswer();

        assertThat(GitHubWebhookDiscussionAnsweredAnswerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionAnsweredEventIsCopied() {
        final GitHubWebhookDiscussionAnsweredEvent fixture = DiscussionCatalogFixtures.webhookDiscussionAnsweredEvent();

        assertThat(GitHubWebhookDiscussionAnsweredEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCategoryChangedChangesIsCopied() {
        final GitHubWebhookDiscussionCategoryChangedChanges fixture =
                DiscussionCatalogFixtures.webhookDiscussionCategoryChangedChanges();

        assertThat(GitHubWebhookDiscussionCategoryChangedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCategoryChangedChangesCategoryIsCopied() {
        final GitHubWebhookDiscussionCategoryChangedChangesCategory fixture =
                DiscussionCatalogFixtures.webhookDiscussionCategoryChangedChangesCategory();

        assertThat(GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCategoryChangedEventIsCopied() {
        final GitHubWebhookDiscussionCategoryChangedEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionCategoryChangedEvent();

        assertThat(GitHubWebhookDiscussionCategoryChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionClosedEventIsCopied() {
        final GitHubWebhookDiscussionClosedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionClosedEvent();

        assertThat(GitHubWebhookDiscussionClosedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCreatedEventIsCopied() {
        final GitHubWebhookDiscussionCreatedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionCreatedEvent();

        assertThat(GitHubWebhookDiscussionCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionDeletedEventIsCopied() {
        final GitHubWebhookDiscussionDeletedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionDeletedEvent();

        assertThat(GitHubWebhookDiscussionDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionEditedEventIsCopied() {
        final GitHubWebhookDiscussionEditedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionEditedEvent();

        assertThat(GitHubWebhookDiscussionEditedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionLabeledEventIsCopied() {
        final GitHubWebhookDiscussionLabeledEvent fixture = DiscussionCatalogFixtures.webhookDiscussionLabeledEvent();

        assertThat(GitHubWebhookDiscussionLabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionLockedEventIsCopied() {
        final GitHubWebhookDiscussionLockedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionLockedEvent();

        assertThat(GitHubWebhookDiscussionLockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionPinnedEventIsCopied() {
        final GitHubWebhookDiscussionPinnedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionPinnedEvent();

        assertThat(GitHubWebhookDiscussionPinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionReopenedEventIsCopied() {
        final GitHubWebhookDiscussionReopenedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionReopenedEvent();

        assertThat(GitHubWebhookDiscussionReopenedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionTransferredChangesIsCopied() {
        final GitHubWebhookDiscussionTransferredChanges fixture =
                DiscussionCatalogFixtures.webhookDiscussionTransferredChanges();

        assertThat(GitHubWebhookDiscussionTransferredChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionTransferredEventIsCopied() {
        final GitHubWebhookDiscussionTransferredEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionTransferredEvent();

        assertThat(GitHubWebhookDiscussionTransferredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionUnansweredEventIsCopied() {
        final GitHubWebhookDiscussionUnansweredEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionUnansweredEvent();

        assertThat(GitHubWebhookDiscussionUnansweredEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionUnlabeledEventIsCopied() {
        final GitHubWebhookDiscussionUnlabeledEvent fixture =
                DiscussionCatalogFixtures.webhookDiscussionUnlabeledEvent();

        assertThat(GitHubWebhookDiscussionUnlabeledEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionUnlockedEventIsCopied() {
        final GitHubWebhookDiscussionUnlockedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionUnlockedEvent();

        assertThat(GitHubWebhookDiscussionUnlockedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionUnpinnedEventIsCopied() {
        final GitHubWebhookDiscussionUnpinnedEvent fixture = DiscussionCatalogFixtures.webhookDiscussionUnpinnedEvent();

        assertThat(GitHubWebhookDiscussionUnpinnedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
