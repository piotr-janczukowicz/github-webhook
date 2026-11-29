package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunStatus;
import java.time.Instant;
import java.util.List;

final class DeploymentStatusCatalogFixtures {

    private DeploymentStatusCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookApp webhookApp() {
        return GitHubWebhookAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(GitHubWebhookAppEvent.BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookIssuesLockedIssuePerformedViaGithubAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDeployment webhookDeployment() {
        return GitHubWebhookDeploymentBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookUser())
                .description("description")
                .environment("environment")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .originalEnvironment("original_environment")
                .payload(GitHubWebhookDeploymentPayload.of("text"))
                .performedViaGithubApp(webhookApp())
                .productionEnvironment(true)
                .ref("ref")
                .repositoryUrl("repository_url")
                .sha("sha")
                .statusesUrl("statuses_url")
                .task("task")
                .transientEnvironment(true)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookDeploymentStatusCreatedCheckRun webhookDeploymentStatusCreatedCheckRun() {
        return GitHubWebhookDeploymentStatusCreatedCheckRunBuilder.builder()
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion.SUCCESS)
                .detailsUrl("details_url")
                .externalId("external_id")
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookDeploymentStatusCreatedCheckRunStatus.QUEUED)
                .url("url")
                .build();
    }

    static GitHubWebhookDeploymentStatusCreatedDeploymentStatus webhookDeploymentStatusCreatedDeploymentStatus() {
        return GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.webhookUser())
                .deploymentUrl("deployment_url")
                .description("description")
                .environment("environment")
                .environmentUrl("environment_url")
                .id(3_000_000_000L)
                .logUrl("log_url")
                .nodeId("node_id")
                .performedViaGithubApp(webhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp())
                .repositoryUrl("repository_url")
                .state("state")
                .targetUrl("target_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp
            webhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp() {
        return GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(
                        GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubAppEvent
                                .BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookIssuesLockedIssuePerformedViaGithubAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDeploymentStatusCreatedEvent webhookDeploymentStatusCreatedEvent() {
        return GitHubWebhookDeploymentStatusCreatedEventBuilder.builder()
                .checkRun(webhookDeploymentStatusCreatedCheckRun())
                .deployment(webhookDeployment())
                .deploymentStatus(webhookDeploymentStatusCreatedDeploymentStatus())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .workflow(CommonCatalogFixtures.webhookWorkflow())
                .workflowRun(webhookDeploymentWorkflowRun())
                .build();
    }

    static GitHubWebhookDeploymentWorkflowRun webhookDeploymentWorkflowRun() {
        return GitHubWebhookDeploymentWorkflowRunBuilder.builder()
                .actor(CommonCatalogFixtures.webhookUser())
                .artifactsUrl("artifacts_url")
                .cancelUrl("cancel_url")
                .checkSuiteId(3_000_000_000L)
                .checkSuiteNodeId("check_suite_node_id")
                .checkSuiteUrl("check_suite_url")
                .conclusion(GitHubWebhookDeploymentWorkflowRunConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .displayTitle("display_title")
                .event("event")
                .headBranch("head_branch")
                .headRepository(CommonCatalogFixtures.webhookDeploymentWorkflowRunHeadRepository())
                .headSha("head_sha")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .jobsUrl("jobs_url")
                .logsUrl("logs_url")
                .name("name")
                .nodeId("node_id")
                .path("path")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .referencedWorkflows(List.of(CommonCatalogFixtures.webhookDeploymentWorkflowRunReferencedWorkflow()))
                .repository(CommonCatalogFixtures.webhookDeploymentWorkflowRunHeadRepository())
                .rerunUrl("rerun_url")
                .runAttempt(1)
                .runNumber(1)
                .runStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubWebhookDeploymentWorkflowRunStatus.REQUESTED)
                .triggeringActor(CommonCatalogFixtures.webhookUser())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .workflowId(3_000_000_000L)
                .workflowUrl("workflow_url")
                .build();
    }
}
