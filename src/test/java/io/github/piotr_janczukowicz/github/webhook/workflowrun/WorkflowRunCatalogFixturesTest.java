package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkflowRunCatalogFixturesTest {

    @Test
    void webhookRepositoryLite_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryLite fixture = WorkflowRunCatalogFixtures.webhookRepositoryLite();

        assertThat(GitHubWebhookRepositoryLiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRun fixture = WorkflowRunCatalogFixtures.webhookWorkflowRun();

        assertThat(GitHubWebhookWorkflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunCompletedEvent fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunCompletedEvent();

        assertThat(GitHubWebhookWorkflowRunCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunInProgressEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunInProgressEvent fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressEvent();

        assertThat(GitHubWebhookWorkflowRunInProgressEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunInProgressWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunInProgressWorkflowRun fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressWorkflowRun();

        assertThat(GitHubWebhookWorkflowRunInProgressWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunInProgressWorkflowRunHeadRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepository fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressWorkflowRunHeadRepository();

        assertThat(GitHubWebhookWorkflowRunInProgressWorkflowRunHeadRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunInProgressWorkflowRunRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunInProgressWorkflowRunRepository fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunInProgressWorkflowRunRepository();

        assertThat(GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunPullRequest fixture = WorkflowRunCatalogFixtures.webhookWorkflowRunPullRequest();

        assertThat(GitHubWebhookWorkflowRunPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunRequestedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunRequestedEvent fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunRequestedEvent();

        assertThat(GitHubWebhookWorkflowRunRequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowRunRequestedWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowRunRequestedWorkflowRun fixture =
                WorkflowRunCatalogFixtures.webhookWorkflowRunRequestedWorkflowRun();

        assertThat(GitHubWebhookWorkflowRunRequestedWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
