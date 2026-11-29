package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookDiscussionCommentEditedChangesTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubWebhookDiscussionCommentEditedChangesBuilder builder =
                GitHubWebhookDiscussionCommentEditedChangesBuilder.builder(
                                DiscussionCommentCatalogFixtures.webhookDiscussionCommentEditedChanges())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }
}
