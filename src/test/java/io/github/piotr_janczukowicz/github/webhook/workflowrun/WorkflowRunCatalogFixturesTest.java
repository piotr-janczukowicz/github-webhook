package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkflowRunCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLiteIsCopied() {
        final GitHubWebhookRepositoryLite fixture = WorkflowRunCatalogFixtures.webhookRepositoryLite();

        assertThat(GitHubWebhookRepositoryLiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunIsCopied() {
        final GitHubWebhookWorkflowRun fixture = WorkflowRunCatalogFixtures.webhookWorkflowRun();

        assertThat(GitHubWebhookWorkflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunCompletedEventIsCopied() {
        final GitHubWebhookWorkflowRunCompletedEvent fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunCompletedEvent();

        assertThat(GitHubWebhookWorkflowRunCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunInProgressEventIsCopied() {
        final GitHubWebhookWorkflowRunInProgressEvent fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressEvent();

        assertThat(GitHubWebhookWorkflowRunInProgressEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunInProgressWorkflowRunIsCopied() {
        final GitHubWebhookWorkflowRunInProgressWorkflowRun fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressWorkflowRun();

        assertThat(GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunInProgressWorkflowRunHeadRepositoryIsCopied() {
        final GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepository fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressWorkflowRunHeadRepository();

        assertThat(GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunInProgressWorkflowRunRepositoryIsCopied() {
        final GitHubWebhookWorkflowRunInProgressWorkflowRunRepository fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressWorkflowRunRepository();

        assertThat(GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunPullRequestIsCopied() {
        final GitHubWebhookWorkflowRunPullRequest fixture = WorkflowRunCatalogFixtures.webhookWorkflowRunPullRequest();

        assertThat(GitHubWebhookWorkflowRunPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunRequestedEventIsCopied() {
        final GitHubWebhookWorkflowRunRequestedEvent fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunRequestedEvent();

        assertThat(GitHubWebhookWorkflowRunRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowRunRequestedWorkflowRunIsCopied() {
        final GitHubWebhookWorkflowRunRequestedWorkflowRun fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunRequestedWorkflowRun();

        assertThat(GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
