package io.github.piotr_janczukowicz.github.webhook.status;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class StatusCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitterIsCopied() {
        final GitHubWebhookCommitter fixture = StatusCatalogFixtures.webhookCommitter();

        assertThat(GitHubWebhookCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusBranchIsCopied() {
        final GitHubWebhookStatusBranch fixture = StatusCatalogFixtures.webhookStatusBranch();

        assertThat(GitHubWebhookStatusBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusBranchCommitIsCopied() {
        final GitHubWebhookStatusBranchCommit fixture = StatusCatalogFixtures.webhookStatusBranchCommit();

        assertThat(GitHubWebhookStatusBranchCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusCommitIsCopied() {
        final GitHubWebhookStatusCommit fixture = StatusCatalogFixtures.webhookStatusCommit();

        assertThat(GitHubWebhookStatusCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusCommitParentIsCopied() {
        final GitHubWebhookStatusCommitParent fixture = StatusCatalogFixtures.webhookStatusCommitParent();

        assertThat(GitHubWebhookStatusCommitParentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusCommitValueIsCopied() {
        final GitHubWebhookStatusCommitValue fixture = StatusCatalogFixtures.webhookStatusCommitValue();

        assertThat(GitHubWebhookStatusCommitValueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusCommitValueTreeIsCopied() {
        final GitHubWebhookStatusCommitValueTree fixture = StatusCatalogFixtures.webhookStatusCommitValueTree();

        assertThat(GitHubWebhookStatusCommitValueTreeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusCommitValueVerificationIsCopied() {
        final GitHubWebhookStatusCommitValueVerification fixture =
                StatusCatalogFixtures.webhookStatusCommitValueVerification();

        assertThat(GitHubWebhookStatusCommitValueVerificationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookStatusEventIsCopied() {
        final GitHubWebhookStatusEvent fixture = StatusCatalogFixtures.webhookStatusEvent();

        assertThat(GitHubWebhookStatusEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserIsCopied() {
        final GitHubWebhookUser fixture = StatusCatalogFixtures.webhookUser();

        assertThat(GitHubWebhookUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
