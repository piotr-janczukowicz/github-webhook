package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import java.time.Instant;
import java.util.List;

final class IssueCommentCatalogFixtures {

    private IssueCommentCatalogFixtures() {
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
                .permissions(webhookAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookAppPermissions webhookAppPermissions() {
        return GitHubWebhookAppPermissionsBuilder.builder()
                .actions(GitHubWebhookAppPermissionsActions.READ)
                .administration(GitHubWebhookAppPermissionsActions.READ)
                .checks(GitHubWebhookAppPermissionsActions.READ)
                .contentReferences(GitHubWebhookAppPermissionsActions.READ)
                .contents(GitHubWebhookAppPermissionsActions.READ)
                .deployments(GitHubWebhookAppPermissionsActions.READ)
                .discussions(GitHubWebhookAppPermissionsActions.READ)
                .emails(GitHubWebhookAppPermissionsActions.READ)
                .environments(GitHubWebhookAppPermissionsActions.READ)
                .issues(GitHubWebhookAppPermissionsActions.READ)
                .keys(GitHubWebhookAppPermissionsActions.READ)
                .members(GitHubWebhookAppPermissionsActions.READ)
                .metadata(GitHubWebhookAppPermissionsActions.READ)
                .organizationAdministration(GitHubWebhookAppPermissionsActions.READ)
                .organizationHooks(GitHubWebhookAppPermissionsActions.READ)
                .organizationPackages(GitHubWebhookAppPermissionsActions.READ)
                .organizationPlan(GitHubWebhookAppPermissionsActions.READ)
                .organizationProjects(GitHubWebhookAppPermissionsActions.READ)
                .organizationSecrets(GitHubWebhookAppPermissionsActions.READ)
                .organizationSelfHostedRunners(GitHubWebhookAppPermissionsActions.READ)
                .organizationUserBlocking(GitHubWebhookAppPermissionsActions.READ)
                .packages(GitHubWebhookAppPermissionsActions.READ)
                .pages(GitHubWebhookAppPermissionsActions.READ)
                .pullRequests(GitHubWebhookAppPermissionsActions.READ)
                .repositoryHooks(GitHubWebhookAppPermissionsActions.READ)
                .repositoryProjects(GitHubWebhookAppPermissionsActions.READ)
                .secretScanningAlerts(GitHubWebhookAppPermissionsActions.READ)
                .secrets(GitHubWebhookAppPermissionsActions.READ)
                .securityEvents(GitHubWebhookAppPermissionsActions.READ)
                .securityScanningAlert(GitHubWebhookAppPermissionsActions.READ)
                .singleFile(GitHubWebhookAppPermissionsActions.READ)
                .statuses(GitHubWebhookAppPermissionsActions.READ)
                .teamDiscussions(GitHubWebhookAppPermissionsActions.READ)
                .vulnerabilityAlerts(GitHubWebhookAppPermissionsActions.READ)
                .workflows(GitHubWebhookAppPermissionsActions.READ)
                .build();
    }

    static GitHubWebhookIssue webhookIssue() {
        return GitHubWebhookIssueBuilder.builder()
                .activeLockReason(GitHubWebhookIssueActiveLockReason.RESOLVED)
                .assignee(CommonCatalogFixtures.webhookIssueAssignee())
                .assignees(List.of(CommonCatalogFixtures.webhookIssueAssignee()))
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .comments(1)
                .commentsUrl("comments_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .labelsUrl("labels_url")
                .locked(true)
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .nodeId("node_id")
                .number(1)
                .performedViaGithubApp(webhookApp())
                .pullRequest(CommonCatalogFixtures.webhookIssuePullRequest())
                .reactions(CommonCatalogFixtures.webhookIssueReactions())
                .repositoryUrl("repository_url")
                .subIssuesSummary(CommonCatalogFixtures.webhookSubIssuesSummary())
                .issueDependenciesSummary(CommonCatalogFixtures.webhookIssueDependenciesSummary())
                .state(GitHubWebhookMilestoneState.OPEN)
                .stateReason("state_reason")
                .timelineUrl("timeline_url")
                .title("title")
                .type(CommonCatalogFixtures.webhookIssueType())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .build();
    }

    static GitHubWebhookIssueComment webhookIssueComment() {
        return GitHubWebhookIssueCommentBuilder.builder()
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issueUrl("issue_url")
                .nodeId("node_id")
                .performedViaGithubApp(CommonCatalogFixtures.webhookIntegration())
                .reactions(CommonCatalogFixtures.webhookReactions())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .pin(CommonCatalogFixtures.webhookPinnedIssueComment())
                .minimized(CommonCatalogFixtures.webhookMinimizedIssueComment())
                .build();
    }

    static GitHubWebhookIssueCommentCreatedComment webhookIssueCommentCreatedComment() {
        return GitHubWebhookIssueCommentCreatedCommentBuilder.builder()
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .issueUrl("issue_url")
                .nodeId("node_id")
                .performedViaGithubApp(CommonCatalogFixtures.webhookIntegration())
                .reactions(CommonCatalogFixtures.webhookReactions())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .pin(CommonCatalogFixtures.webhookPinnedIssueComment())
                .minimized(CommonCatalogFixtures.webhookMinimizedIssueComment())
                .user(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookIssueCommentCreatedEvent webhookIssueCommentCreatedEvent() {
        return GitHubWebhookIssueCommentCreatedEventBuilder.builder()
                .comment(webhookIssueCommentCreatedComment())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .issue(webhookIssueCommentCreatedIssue())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueCommentCreatedIssue webhookIssueCommentCreatedIssue() {
        return GitHubWebhookIssueCommentCreatedIssueBuilder.builder()
                .activeLockReason(GitHubWebhookIssueActiveLockReason.RESOLVED)
                .assignee(CommonCatalogFixtures.webhookIssueAssignee())
                .assignees(List.of(CommonCatalogFixtures.webhookIssueAssignee()))
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .comments(1)
                .commentsUrl("comments_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .labelsUrl("labels_url")
                .locked(true)
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .nodeId("node_id")
                .number(1)
                .performedViaGithubApp(webhookIssueCommentCreatedIssuePerformedViaGithubApp())
                .pullRequest(CommonCatalogFixtures.webhookIssuePullRequest())
                .reactions(CommonCatalogFixtures.webhookIssueReactions())
                .repositoryUrl("repository_url")
                .subIssuesSummary(CommonCatalogFixtures.webhookSubIssuesSummary())
                .issueDependenciesSummary(CommonCatalogFixtures.webhookIssueDependenciesSummary())
                .state(GitHubWebhookMilestoneState.OPEN)
                .stateReason("state_reason")
                .timelineUrl("timeline_url")
                .title("title")
                .type(CommonCatalogFixtures.webhookIssueType())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .build();
    }

    static GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubApp
            webhookIssueCommentCreatedIssuePerformedViaGithubApp() {
        return GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent.BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookIssuesReopenedIssuePerformedViaGithubAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookIssueCommentDeletedEvent webhookIssueCommentDeletedEvent() {
        return GitHubWebhookIssueCommentDeletedEventBuilder.builder()
                .comment(webhookIssueComment())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .issue(webhookIssueCommentDeletedIssue())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueCommentDeletedIssue webhookIssueCommentDeletedIssue() {
        return GitHubWebhookIssueCommentDeletedIssueBuilder.builder()
                .activeLockReason(GitHubWebhookIssueActiveLockReason.RESOLVED)
                .assignee(CommonCatalogFixtures.webhookIssueAssignee())
                .assignees(List.of(CommonCatalogFixtures.webhookIssueAssignee()))
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .comments(1)
                .commentsUrl("comments_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .labelsUrl("labels_url")
                .locked(true)
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .nodeId("node_id")
                .number(1)
                .performedViaGithubApp(CommonCatalogFixtures.webhookIssuePerformedViaGithubApp())
                .pullRequest(CommonCatalogFixtures.webhookIssuePullRequest())
                .reactions(CommonCatalogFixtures.webhookIssueReactions())
                .repositoryUrl("repository_url")
                .subIssuesSummary(CommonCatalogFixtures.webhookSubIssuesSummary())
                .issueDependenciesSummary(CommonCatalogFixtures.webhookIssueDependenciesSummary())
                .state(GitHubWebhookMilestoneState.OPEN)
                .stateReason("state_reason")
                .timelineUrl("timeline_url")
                .title("title")
                .type(CommonCatalogFixtures.webhookIssueType())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .build();
    }

    static GitHubWebhookIssueCommentEditedEvent webhookIssueCommentEditedEvent() {
        return GitHubWebhookIssueCommentEditedEventBuilder.builder()
                .changes(CommonCatalogFixtures.webhookIssueCommentEditedChanges())
                .comment(webhookIssueComment())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .issue(webhookIssueCommentEditedIssue())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueCommentEditedIssue webhookIssueCommentEditedIssue() {
        return GitHubWebhookIssueCommentEditedIssueBuilder.builder()
                .activeLockReason(GitHubWebhookIssueActiveLockReason.RESOLVED)
                .assignee(CommonCatalogFixtures.webhookIssueAssignee())
                .assignees(List.of(CommonCatalogFixtures.webhookIssueAssignee()))
                .authorAssociation(GitHubWebhookIssueAuthorAssociation.COLLABORATOR)
                .body("body")
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .comments(1)
                .commentsUrl("comments_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .labelsUrl("labels_url")
                .locked(true)
                .milestone(CommonCatalogFixtures.webhookMilestone())
                .nodeId("node_id")
                .number(1)
                .performedViaGithubApp(webhookIssueCommentEditedIssuePerformedViaGithubApp())
                .pullRequest(CommonCatalogFixtures.webhookIssuePullRequest())
                .reactions(CommonCatalogFixtures.webhookIssueReactions())
                .repositoryUrl("repository_url")
                .subIssuesSummary(CommonCatalogFixtures.webhookSubIssuesSummary())
                .issueDependenciesSummary(CommonCatalogFixtures.webhookIssueDependenciesSummary())
                .state(GitHubWebhookMilestoneState.OPEN)
                .stateReason("state_reason")
                .timelineUrl("timeline_url")
                .title("title")
                .type(CommonCatalogFixtures.webhookIssueType())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .user(CommonCatalogFixtures.webhookIssueAssignee())
                .build();
    }

    static GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp
            webhookIssueCommentEditedIssuePerformedViaGithubApp() {
        return GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .events(List.of(GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent.BRANCH_PROTECTION_RULE))
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .name("name")
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.webhookUser())
                .permissions(CommonCatalogFixtures.webhookIssueCommentEditedIssuePerformedViaGithubAppPermissions())
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookIssueCommentPinnedEvent webhookIssueCommentPinnedEvent() {
        return GitHubWebhookIssueCommentPinnedEventBuilder.builder()
                .comment(webhookIssueComment())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .issue(webhookIssue())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookIssueCommentUnpinnedEvent webhookIssueCommentUnpinnedEvent() {
        return GitHubWebhookIssueCommentUnpinnedEventBuilder.builder()
                .comment(webhookIssueComment())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .issue(webhookIssue())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
