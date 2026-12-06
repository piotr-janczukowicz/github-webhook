package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeGroupCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeGroupIsCopied() {
        final GitHubWebhookMergeGroup fixture = MergeGroupCatalogFixtures.webhookMergeGroup();

        assertThat(GitHubWebhookMergeGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeGroupChecksRequestedEventIsCopied() {
        final GitHubWebhookMergeGroupChecksRequestedEvent fixture =
                MergeGroupCatalogFixtures.webhookMergeGroupChecksRequestedEvent();

        assertThat(GitHubWebhookMergeGroupChecksRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeGroupDestroyedEventIsCopied() {
        final GitHubWebhookMergeGroupDestroyedEvent fixture =
                MergeGroupCatalogFixtures.webhookMergeGroupDestroyedEvent();

        assertThat(GitHubWebhookMergeGroupDestroyedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimpleCommitIsCopied() {
        final GitHubWebhookSimpleCommit fixture = MergeGroupCatalogFixtures.webhookSimpleCommit();

        assertThat(GitHubWebhookSimpleCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimpleCommitAuthorIsCopied() {
        final GitHubWebhookSimpleCommitAuthor fixture = MergeGroupCatalogFixtures.webhookSimpleCommitAuthor();

        assertThat(GitHubWebhookSimpleCommitAuthorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
