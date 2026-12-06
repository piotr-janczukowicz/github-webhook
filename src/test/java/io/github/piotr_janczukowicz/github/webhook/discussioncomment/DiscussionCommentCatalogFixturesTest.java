package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DiscussionCommentCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCommentCreatedEventIsCopied() {
        final GitHubWebhookDiscussionCommentCreatedEvent fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentCreatedEvent();

        assertThat(GitHubWebhookDiscussionCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCommentDeletedEventIsCopied() {
        final GitHubWebhookDiscussionCommentDeletedEvent fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentDeletedEvent();

        assertThat(GitHubWebhookDiscussionCommentDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCommentEditedChangesIsCopied() {
        final GitHubWebhookDiscussionCommentEditedChanges fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedChanges();

        assertThat(GitHubWebhookDiscussionCommentEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCommentEditedCommentIsCopied() {
        final GitHubWebhookDiscussionCommentEditedComment fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedComment();

        assertThat(GitHubWebhookDiscussionCommentEditedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiscussionCommentEditedEventIsCopied() {
        final GitHubWebhookDiscussionCommentEditedEvent fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedEvent();

        assertThat(GitHubWebhookDiscussionCommentEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
