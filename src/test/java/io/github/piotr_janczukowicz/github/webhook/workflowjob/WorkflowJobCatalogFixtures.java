package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class WorkflowJobCatalogFixtures {

    private WorkflowJobCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookWorkflowJob webhookWorkflowJob() {
        return GitHubWebhookWorkflowJobBuilder.builder()
                .checkRunUrl("check_run_url")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookWorkflowJobConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of("label"))
                .name("name")
                .nodeId("node_id")
                .runAttempt(1)
                .runId(3_000_000_000L)
                .runUrl("run_url")
                .runnerGroupId(3_000_000_000L)
                .runnerGroupName("runner_group_name")
                .runnerId(3_000_000_000L)
                .runnerName("runner_name")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobStatus.QUEUED)
                .headBranch("head_branch")
                .workflowName("workflow_name")
                .steps(List.of(webhookWorkflowStep()))
                .url("url")
                .build();
    }

    static GitHubWebhookWorkflowJobCompletedEvent webhookWorkflowJobCompletedEvent() {
        return GitHubWebhookWorkflowJobCompletedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .workflowJob(webhookWorkflowJob())
                .deployment(CommonCatalogFixtures.webhookDeployment())
                .build();
    }

    static GitHubWebhookWorkflowJobInProgressEvent webhookWorkflowJobInProgressEvent() {
        return GitHubWebhookWorkflowJobInProgressEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .workflowJob(webhookWorkflowJobInProgressWorkflowJob())
                .deployment(CommonCatalogFixtures.webhookDeployment())
                .build();
    }

    static GitHubWebhookWorkflowJobInProgressWorkflowJob webhookWorkflowJobInProgressWorkflowJob() {
        return GitHubWebhookWorkflowJobInProgressWorkflowJobBuilder.builder()
                .checkRunUrl("check_run_url")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookWorkflowJobInProgressWorkflowJobConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of("label"))
                .name("name")
                .nodeId("node_id")
                .runAttempt(1)
                .runId(3_000_000_000L)
                .runUrl("run_url")
                .runnerGroupId(3_000_000_000L)
                .runnerGroupName("runner_group_name")
                .runnerId(3_000_000_000L)
                .runnerName("runner_name")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobInProgressWorkflowJobStatus.IN_PROGRESS)
                .headBranch("head_branch")
                .workflowName("workflow_name")
                .steps(List.of(webhookWorkflowJobInProgressWorkflowJobStep()))
                .url("url")
                .build();
    }

    static GitHubWebhookWorkflowJobInProgressWorkflowJobStep webhookWorkflowJobInProgressWorkflowJobStep() {
        return GitHubWebhookWorkflowJobInProgressWorkflowJobStepBuilder.builder()
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.FAILURE)
                .name("name")
                .number(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobInProgressWorkflowJobStepStatus.IN_PROGRESS)
                .build();
    }

    static GitHubWebhookWorkflowJobQueuedEvent webhookWorkflowJobQueuedEvent() {
        return GitHubWebhookWorkflowJobQueuedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .workflowJob(webhookWorkflowJobQueuedWorkflowJob())
                .deployment(CommonCatalogFixtures.webhookDeployment())
                .build();
    }

    static GitHubWebhookWorkflowJobQueuedWorkflowJob webhookWorkflowJobQueuedWorkflowJob() {
        return GitHubWebhookWorkflowJobQueuedWorkflowJobBuilder.builder()
                .checkRunUrl("check_run_url")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion("conclusion")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of("label"))
                .name("name")
                .nodeId("node_id")
                .runAttempt(1)
                .runId(3_000_000_000L)
                .runUrl("run_url")
                .runnerGroupId(3_000_000_000L)
                .runnerGroupName("runner_group_name")
                .runnerId(3_000_000_000L)
                .runnerName("runner_name")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobStatus.QUEUED)
                .headBranch("head_branch")
                .workflowName("workflow_name")
                .steps(List.of(webhookWorkflowJobQueuedWorkflowJobStep()))
                .url("url")
                .build();
    }

    static GitHubWebhookWorkflowJobQueuedWorkflowJobStep webhookWorkflowJobQueuedWorkflowJobStep() {
        return GitHubWebhookWorkflowJobQueuedWorkflowJobStepBuilder.builder()
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.FAILURE)
                .name("name")
                .number(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobQueuedWorkflowJobStepStatus.COMPLETED)
                .build();
    }

    static GitHubWebhookWorkflowJobWaitingEvent webhookWorkflowJobWaitingEvent() {
        return GitHubWebhookWorkflowJobWaitingEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .workflowJob(webhookWorkflowJobWaitingWorkflowJob())
                .deployment(CommonCatalogFixtures.webhookDeployment())
                .build();
    }

    static GitHubWebhookWorkflowJobWaitingWorkflowJob webhookWorkflowJobWaitingWorkflowJob() {
        return GitHubWebhookWorkflowJobWaitingWorkflowJobBuilder.builder()
                .checkRunUrl("check_run_url")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion("conclusion")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of("label"))
                .name("name")
                .nodeId("node_id")
                .runAttempt(1)
                .runId(3_000_000_000L)
                .runUrl("run_url")
                .runnerGroupId(3_000_000_000L)
                .runnerGroupName("runner_group_name")
                .runnerId(3_000_000_000L)
                .runnerName("runner_name")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headBranch("head_branch")
                .workflowName("workflow_name")
                .status(GitHubWebhookWorkflowJobStatus.QUEUED)
                .steps(List.of(webhookWorkflowJobWaitingWorkflowJobStep()))
                .url("url")
                .build();
    }

    static GitHubWebhookWorkflowJobWaitingWorkflowJobStep webhookWorkflowJobWaitingWorkflowJobStep() {
        return GitHubWebhookWorkflowJobWaitingWorkflowJobStepBuilder.builder()
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.FAILURE)
                .name("name")
                .number(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobWaitingWorkflowJobStepStatus.COMPLETED)
                .build();
    }

    static GitHubWebhookWorkflowStep webhookWorkflowStep() {
        return GitHubWebhookWorkflowStepBuilder.builder()
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookWorkflowJobInProgressWorkflowJobStepConclusion.FAILURE)
                .name("name")
                .number(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookWorkflowJobInProgressWorkflowJobStatus.IN_PROGRESS)
                .build();
    }
}
