package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeGroupCatalogFixturesTest {

    @Test
    void webhookMergeGroup_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMergeGroup fixture = MergeGroupCatalogFixtures.webhookMergeGroup();

        assertThat(GitHubWebhookMergeGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMergeGroupChecksRequestedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMergeGroupChecksRequestedEvent fixture =
                MergeGroupCatalogFixtures.webhookMergeGroupChecksRequestedEvent();

        assertThat(GitHubWebhookMergeGroupChecksRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMergeGroupDestroyedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMergeGroupDestroyedEvent fixture =
                MergeGroupCatalogFixtures.webhookMergeGroupDestroyedEvent();

        assertThat(GitHubWebhookMergeGroupDestroyedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimpleCommit_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimpleCommit fixture = MergeGroupCatalogFixtures.webhookSimpleCommit();

        assertThat(GitHubWebhookSimpleCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookSimpleCommitAuthor_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimpleCommitAuthor fixture = MergeGroupCatalogFixtures.webhookSimpleCommitAuthor();

        assertThat(GitHubWebhookSimpleCommitAuthorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
