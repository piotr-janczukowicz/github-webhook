package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitCommentCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentCreatedCommentIsCopied() {
        final GitHubWebhookCommitCommentCreatedComment fixture =
                CommitCommentCatalogFixtures.webhookCommitCommentCreatedComment();

        assertThat(GitHubWebhookCommitCommentCreatedCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentCreatedEventIsCopied() {
        final GitHubWebhookCommitCommentCreatedEvent fixture =
                CommitCommentCatalogFixtures.webhookCommitCommentCreatedEvent();

        assertThat(GitHubWebhookCommitCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
