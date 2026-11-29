package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DiscussionCommentCatalogFixturesTest {

    @Test
    void webhookDiscussionCommentCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCommentCreatedEvent fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentCreatedEvent();

        assertThat(GitHubWebhookDiscussionCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCommentDeletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCommentDeletedEvent fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentDeletedEvent();

        assertThat(GitHubWebhookDiscussionCommentDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCommentEditedChanges_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCommentEditedChanges fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedChanges();

        assertThat(GitHubWebhookDiscussionCommentEditedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCommentEditedComment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCommentEditedComment fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedComment();

        assertThat(GitHubWebhookDiscussionCommentEditedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDiscussionCommentEditedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDiscussionCommentEditedEvent fixture =
                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedEvent();

        assertThat(GitHubWebhookDiscussionCommentEditedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
