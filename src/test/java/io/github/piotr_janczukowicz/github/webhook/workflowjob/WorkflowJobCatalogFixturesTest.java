package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkflowJobCatalogFixturesTest {

    @Test
    void webhookWorkflowJob_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJob fixture = WorkflowJobCatalogFixtures.webhookWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobCompletedEvent fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobCompletedEvent();

        assertThat(GitHubWebhookWorkflowJobCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobInProgressEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobInProgressEvent fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobInProgressEvent();

        assertThat(GitHubWebhookWorkflowJobInProgressEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobInProgressWorkflowJob_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobInProgressWorkflowJob fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobInProgressWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobInProgressWorkflowJobStep_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobInProgressWorkflowJobStep fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobInProgressWorkflowJobStep();

        assertThat(GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobQueuedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobQueuedEvent fixture = WorkflowJobCatalogFixtures.webhookWorkflowJobQueuedEvent();

        assertThat(GitHubWebhookWorkflowJobQueuedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobQueuedWorkflowJob_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobQueuedWorkflowJob fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobQueuedWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobQueuedWorkflowJobStep_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobQueuedWorkflowJobStep fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobQueuedWorkflowJobStep();

        assertThat(GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobWaitingEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobWaitingEvent fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobWaitingEvent();

        assertThat(GitHubWebhookWorkflowJobWaitingEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobWaitingWorkflowJob_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobWaitingWorkflowJob fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobWaitingWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowJobWaitingWorkflowJobStep_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowJobWaitingWorkflowJobStep fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobWaitingWorkflowJobStep();

        assertThat(GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookWorkflowStep_shouldEqualItsBuilderCopy() {
        final GitHubWebhookWorkflowStep fixture = WorkflowJobCatalogFixtures.webhookWorkflowStep();

        assertThat(GitHubWebhookWorkflowStepBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
