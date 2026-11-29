package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationProjects;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsProfile;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteCompletedCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentWorkflowRunConclusion;
import java.time.Instant;
import java.util.List;

final class CheckSuiteCatalogFixtures {

    private CheckSuiteCatalogFixtures() {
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
                .clientId("client_id")
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookIssuesReopenedIssuePerformedViaGithubAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookCheckSuiteCompletedCheckSuite webhookCheckSuiteCompletedCheckSuite() {
        return GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder.builder()
                .after("after")
                .app(webhookApp())
                .before("before")
                .checkRunsUrl("check_runs_url")
                .conclusion(GitHubWebhookCheckSuiteCompletedCheckSuiteConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headBranch("head_branch")
                .headCommit(CommonCatalogFixtures.webhookSimpleCommit())
                .headSha("head_sha")
                .id(3_000_000_000L)
                .latestCheckRunsCount(1)
                .nodeId("node_id")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .rerequestable(true)
                .runsRerequestable(true)
                .status(GitHubWebhookCheckSuiteCompletedCheckSuiteStatus.REQUESTED)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookCheckSuiteCompletedEvent webhookCheckSuiteCompletedEvent() {
        return GitHubWebhookCheckSuiteCompletedEventBuilder.builder()
                .checkSuite(webhookCheckSuiteCompletedCheckSuite())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCheckSuiteRequestedCheckSuite webhookCheckSuiteRequestedCheckSuite() {
        return GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder.builder()
                .after("after")
                .app(webhookCheckSuiteRequestedCheckSuiteApp())
                .before("before")
                .checkRunsUrl("check_runs_url")
                .conclusion(GitHubWebhookCheckSuiteRequestedCheckSuiteConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headBranch("head_branch")
                .headCommit(CommonCatalogFixtures.webhookSimpleCommit())
                .headSha("head_sha")
                .id(3_000_000_000L)
                .latestCheckRunsCount(1)
                .nodeId("node_id")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .rerequestable(true)
                .runsRerequestable(true)
                .status(GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.REQUESTED)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookCheckSuiteRequestedCheckSuiteApp webhookCheckSuiteRequestedCheckSuiteApp() {
        return GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(GitHubWebhookCheckSuiteRequestedCheckSuiteAppEvent.BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .clientId("client_id")
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(webhookCheckSuiteRequestedCheckSuiteAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions
            webhookCheckSuiteRequestedCheckSuiteAppPermissions() {
        return GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder.builder()
                .actions(GitHubWebhookAppPermissionsActions.READ)
                .administration(GitHubWebhookAppPermissionsActions.READ)
                .artifactMetadata(GitHubWebhookAppPermissionsActions.READ)
                .attestations(GitHubWebhookAppPermissionsActions.READ)
                .checks(GitHubWebhookAppPermissionsActions.READ)
                .codeQuality(GitHubWebhookAppPermissionsActions.READ)
                .contentReferences(GitHubWebhookAppPermissionsActions.READ)
                .contents(GitHubWebhookAppPermissionsActions.READ)
                .copilotRequests(GitHubWebhookAppPermissionsProfile.WRITE)
                .deployments(GitHubWebhookAppPermissionsActions.READ)
                .discussions(GitHubWebhookAppPermissionsActions.READ)
                .drives(GitHubWebhookAppPermissionsActions.READ)
                .emails(GitHubWebhookAppPermissionsActions.READ)
                .environments(GitHubWebhookAppPermissionsActions.READ)
                .issues(GitHubWebhookAppPermissionsActions.READ)
                .keys(GitHubWebhookAppPermissionsActions.READ)
                .members(GitHubWebhookAppPermissionsActions.READ)
                .mergeQueues(GitHubWebhookAppPermissionsActions.READ)
                .metadata(GitHubWebhookAppPermissionsActions.READ)
                .models(GitHubWebhookAppPermissionsActions.READ)
                .organizationAdministration(GitHubWebhookAppPermissionsActions.READ)
                .organizationHooks(GitHubWebhookAppPermissionsActions.READ)
                .organizationPackages(GitHubWebhookAppPermissionsActions.READ)
                .organizationPlan(GitHubWebhookAppPermissionsActions.READ)
                .organizationProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .organizationSecrets(GitHubWebhookAppPermissionsActions.READ)
                .organizationSelfHostedRunners(GitHubWebhookAppPermissionsActions.READ)
                .organizationUserBlocking(GitHubWebhookAppPermissionsActions.READ)
                .packages(GitHubWebhookAppPermissionsActions.READ)
                .pages(GitHubWebhookAppPermissionsActions.READ)
                .pullRequests(GitHubWebhookAppPermissionsActions.READ)
                .repositoryHooks(GitHubWebhookAppPermissionsActions.READ)
                .repositoryProjects(GitHubWebhookAppPermissionsOrganizationProjects.READ)
                .secretScanningAlerts(GitHubWebhookAppPermissionsActions.READ)
                .secrets(GitHubWebhookAppPermissionsActions.READ)
                .securityEvents(GitHubWebhookAppPermissionsActions.READ)
                .securityScanningAlert(GitHubWebhookAppPermissionsActions.READ)
                .singleFile(GitHubWebhookAppPermissionsActions.READ)
                .statuses(GitHubWebhookAppPermissionsActions.READ)
                .vulnerabilityAlerts(GitHubWebhookAppPermissionsActions.READ)
                .workflows(GitHubWebhookAppPermissionsActions.READ)
                .build();
    }

    static GitHubWebhookCheckSuiteRequestedEvent webhookCheckSuiteRequestedEvent() {
        return GitHubWebhookCheckSuiteRequestedEventBuilder.builder()
                .checkSuite(webhookCheckSuiteRequestedCheckSuite())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCheckSuiteRerequestedCheckSuite webhookCheckSuiteRerequestedCheckSuite() {
        return GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder.builder()
                .after("after")
                .app(webhookCheckSuiteRerequestedCheckSuiteApp())
                .before("before")
                .checkRunsUrl("check_runs_url")
                .conclusion(GitHubWebhookDeploymentWorkflowRunConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headBranch("head_branch")
                .headCommit(CommonCatalogFixtures.webhookSimpleCommit())
                .headSha("head_sha")
                .id(3_000_000_000L)
                .latestCheckRunsCount(1)
                .nodeId("node_id")
                .pullRequests(List.of(CommonCatalogFixtures.webhookCheckRunPullRequest()))
                .rerequestable(true)
                .runsRerequestable(true)
                .status(GitHubWebhookCheckSuiteRequestedCheckSuiteStatus.REQUESTED)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookCheckSuiteRerequestedCheckSuiteApp webhookCheckSuiteRerequestedCheckSuiteApp() {
        return GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(GitHubWebhookCheckSuiteRerequestedCheckSuiteAppEvent.BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .clientId("client_id")
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(webhookCheckSuiteRequestedCheckSuiteAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookCheckSuiteRerequestedEvent webhookCheckSuiteRerequestedEvent() {
        return GitHubWebhookCheckSuiteRerequestedEventBuilder.builder()
                .checkSuite(webhookCheckSuiteRerequestedCheckSuite())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
