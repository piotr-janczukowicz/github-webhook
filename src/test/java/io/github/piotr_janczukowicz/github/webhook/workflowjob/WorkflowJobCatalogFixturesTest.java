package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkflowJobCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobIsCopied() {
        final GitHubWebhookWorkflowJob fixture = WorkflowJobCatalogFixtures.webhookWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobCompletedEventIsCopied() {
        final GitHubWebhookWorkflowJobCompletedEvent fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobCompletedEvent();

        assertThat(GitHubWebhookWorkflowJobCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobInProgressEventIsCopied() {
        final GitHubWebhookWorkflowJobInProgressEvent fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobInProgressEvent();

        assertThat(GitHubWebhookWorkflowJobInProgressEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobInProgressWorkflowJobIsCopied() {
        final GitHubWebhookWorkflowJobInProgressWorkflowJob fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobInProgressWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobInProgressWorkflowJobStepIsCopied() {
        final GitHubWebhookWorkflowJobInProgressWorkflowJobStep fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobInProgressWorkflowJobStep();

        assertThat(GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobQueuedEventIsCopied() {
        final GitHubWebhookWorkflowJobQueuedEvent fixture = WorkflowJobCatalogFixtures.webhookWorkflowJobQueuedEvent();

        assertThat(GitHubWebhookWorkflowJobQueuedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobQueuedWorkflowJobIsCopied() {
        final GitHubWebhookWorkflowJobQueuedWorkflowJob fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobQueuedWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobQueuedWorkflowJobStepIsCopied() {
        final GitHubWebhookWorkflowJobQueuedWorkflowJobStep fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobQueuedWorkflowJobStep();

        assertThat(GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobWaitingEventIsCopied() {
        final GitHubWebhookWorkflowJobWaitingEvent fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobWaitingEvent();

        assertThat(GitHubWebhookWorkflowJobWaitingEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobWaitingWorkflowJobIsCopied() {
        final GitHubWebhookWorkflowJobWaitingWorkflowJob fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobWaitingWorkflowJob();

        assertThat(GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowJobWaitingWorkflowJobStepIsCopied() {
        final GitHubWebhookWorkflowJobWaitingWorkflowJobStep fixture =
                WorkflowJobCatalogFixtures.webhookWorkflowJobWaitingWorkflowJobStep();

        assertThat(GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkflowStepIsCopied() {
        final GitHubWebhookWorkflowStep fixture = WorkflowJobCatalogFixtures.webhookWorkflowStep();

        assertThat(GitHubWebhookWorkflowStepBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
