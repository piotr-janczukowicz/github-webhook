package io.github.piotr_janczukowicz.github.webhook.status;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class StatusCatalogFixturesTest {

    @Test
    void webhookCommitter_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCommitter fixture = StatusCatalogFixtures.webhookCommitter();

        assertThat(GitHubWebhookCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookStatusBranch_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusBranch fixture = StatusCatalogFixtures.webhookStatusBranch();

        assertThat(GitHubWebhookStatusBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookStatusBranchCommit_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusBranchCommit fixture = StatusCatalogFixtures.webhookStatusBranchCommit();

        assertThat(GitHubWebhookStatusBranchCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookStatusCommit_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusCommit fixture = StatusCatalogFixtures.webhookStatusCommit();

        assertThat(GitHubWebhookStatusCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookStatusCommitParent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusCommitParent fixture = StatusCatalogFixtures.webhookStatusCommitParent();

        assertThat(GitHubWebhookStatusCommitParentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookStatusCommitValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusCommitValue fixture = StatusCatalogFixtures.webhookStatusCommitValue();

        assertThat(GitHubWebhookStatusCommitValueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookStatusCommitValueTree_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusCommitValueTree fixture = StatusCatalogFixtures.webhookStatusCommitValueTree();

        assertThat(GitHubWebhookStatusCommitValueTreeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookStatusCommitValueVerification_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusCommitValueVerification fixture =
                StatusCatalogFixtures.webhookStatusCommitValueVerification();

        assertThat(GitHubWebhookStatusCommitValueVerificationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookStatusEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookStatusEvent fixture = StatusCatalogFixtures.webhookStatusEvent();

        assertThat(GitHubWebhookStatusEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookUser_shouldEqualItsBuilderCopy() {
        final GitHubWebhookUser fixture = StatusCatalogFixtures.webhookUser();

        assertThat(GitHubWebhookUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
