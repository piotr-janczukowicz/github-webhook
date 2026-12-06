package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

final class CodeScanningAlertCatalogFixtures {

    private CodeScanningAlertCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookAlertInstance webhookAlertInstance() {
        return GitHubWebhookAlertInstanceBuilder.builder()
                .analysisKey("analysis_key")
                .category("category")
                .classifications(List.of("classification"))
                .commitSha("commit_sha")
                .environment("environment")
                .location(webhookAlertInstanceLocation())
                .message(webhookAlertInstanceMessage())
                .ref("ref")
                .state(GitHubWebhookAlertInstanceState.OPEN)
                .build();
    }

    static GitHubWebhookAlertInstanceLocation webhookAlertInstanceLocation() {
        return GitHubWebhookAlertInstanceLocationBuilder.builder()
                .endColumn(1)
                .endLine(1)
                .path("path")
                .startColumn(1)
                .startLine(1)
                .build();
    }

    static GitHubWebhookAlertInstanceMessage webhookAlertInstanceMessage() {
        return GitHubWebhookAlertInstanceMessageBuilder.builder().text("text").build();
    }

    static GitHubWebhookCodeScanningAlertAppearedInBranchAlert webhookCodeScanningAlertAppearedInBranchAlert() {
        return GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder.builder()
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.webhookUser())
                .dismissedComment("dismissed_comment")
                .dismissedReason(GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.FALSE_POSITIVE)
                .htmlUrl("html_url")
                .mostRecentInstance(webhookAlertInstance())
                .number(1)
                .rule(webhookCodeScanningAlertReopenedByUserAlertRule())
                .state(GitHubWebhookAlertInstanceState.OPEN)
                .tool(webhookCodeScanningAlertReopenedByUserAlertTool())
                .url("url")
                .build();
    }

    static GitHubWebhookCodeScanningAlertAppearedInBranchEvent webhookCodeScanningAlertAppearedInBranchEvent() {
        return GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder.builder()
                .alert(webhookCodeScanningAlertAppearedInBranchAlert())
                .commitOid("commit_oid")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertClosedByUserAlert webhookCodeScanningAlertClosedByUserAlert() {
        return GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder.builder()
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.webhookUser())
                .dismissedComment("dismissed_comment")
                .dismissedReason(GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.FALSE_POSITIVE)
                .htmlUrl("html_url")
                .mostRecentInstance(webhookAlertInstance())
                .number(1)
                .rule(webhookCodeScanningAlertFixedAlertRule())
                .state(GitHubWebhookCodeScanningAlertClosedByUserAlertState.DISMISSED)
                .tool(webhookCodeScanningAlertFixedAlertTool())
                .url("url")
                .dismissalApprovedBy(CommonCatalogFixtures.webhookUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertClosedByUserEvent webhookCodeScanningAlertClosedByUserEvent() {
        return GitHubWebhookCodeScanningAlertClosedByUserEventBuilder.builder()
                .alert(webhookCodeScanningAlertClosedByUserAlert())
                .commitOid("commit_oid")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertCreatedAlert webhookCodeScanningAlertCreatedAlert() {
        return GitHubWebhookCodeScanningAlertCreatedAlertBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedComment("dismissed_comment")
                .htmlUrl("html_url")
                .instancesUrl("instances_url")
                .mostRecentInstance(webhookAlertInstance())
                .number(1)
                .rule(webhookCodeScanningAlertFixedAlertRule())
                .state(GitHubWebhookCodeScanningAlertCreatedAlertState.OPEN)
                .tool(webhookCodeScanningAlertFixedAlertTool())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .build();
    }

    static GitHubWebhookCodeScanningAlertCreatedEvent webhookCodeScanningAlertCreatedEvent() {
        return GitHubWebhookCodeScanningAlertCreatedEventBuilder.builder()
                .alert(webhookCodeScanningAlertCreatedAlert())
                .commitOid("commit_oid")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertFixedAlert webhookCodeScanningAlertFixedAlert() {
        return GitHubWebhookCodeScanningAlertFixedAlertBuilder.builder()
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.webhookUser())
                .dismissedComment("dismissed_comment")
                .dismissedReason(GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.FALSE_POSITIVE)
                .htmlUrl("html_url")
                .instancesUrl("instances_url")
                .mostRecentInstance(webhookAlertInstance())
                .number(1)
                .rule(webhookCodeScanningAlertFixedAlertRule())
                .state(GitHubWebhookCodeScanningAlertFixedAlertState.FIXED)
                .tool(webhookCodeScanningAlertFixedAlertTool())
                .url("url")
                .build();
    }

    static GitHubWebhookCodeScanningAlertFixedAlertRule webhookCodeScanningAlertFixedAlertRule() {
        return GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder.builder()
                .description("description")
                .fullDescription("full_description")
                .help("help")
                .helpUri("help_uri")
                .id("id")
                .name("name")
                .severity(GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity.NONE)
                .tags(List.of("tag"))
                .build();
    }

    static GitHubWebhookCodeScanningAlertFixedAlertTool webhookCodeScanningAlertFixedAlertTool() {
        return GitHubWebhookCodeScanningAlertFixedAlertToolBuilder.builder()
                .guid("guid")
                .name("name")
                .version("version")
                .build();
    }

    static GitHubWebhookCodeScanningAlertFixedEvent webhookCodeScanningAlertFixedEvent() {
        return GitHubWebhookCodeScanningAlertFixedEventBuilder.builder()
                .alert(webhookCodeScanningAlertFixedAlert())
                .commitOid("commit_oid")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertReopenedAlert webhookCodeScanningAlertReopenedAlert() {
        return GitHubWebhookCodeScanningAlertReopenedAlertBuilder.builder()
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(Map.of("key", "value"))
                .dismissedComment("dismissed_comment")
                .dismissedReason(GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason.FALSE_POSITIVE)
                .htmlUrl("html_url")
                .instancesUrl("instances_url")
                .mostRecentInstance(webhookAlertInstance())
                .number(1)
                .rule(webhookCodeScanningAlertFixedAlertRule())
                .state(GitHubWebhookAlertInstanceState.OPEN)
                .tool(webhookCodeScanningAlertFixedAlertTool())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookCodeScanningAlertReopenedByUserAlert webhookCodeScanningAlertReopenedByUserAlert() {
        return GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder.builder()
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedComment("dismissed_comment")
                .htmlUrl("html_url")
                .mostRecentInstance(webhookAlertInstance())
                .number(1)
                .rule(webhookCodeScanningAlertReopenedByUserAlertRule())
                .state(GitHubWebhookCodeScanningAlertReopenedByUserAlertState.OPEN)
                .tool(webhookCodeScanningAlertReopenedByUserAlertTool())
                .url("url")
                .build();
    }

    static GitHubWebhookCodeScanningAlertReopenedByUserAlertRule webhookCodeScanningAlertReopenedByUserAlertRule() {
        return GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder.builder()
                .description("description")
                .id("id")
                .severity(GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity.NONE)
                .build();
    }

    static GitHubWebhookCodeScanningAlertReopenedByUserAlertTool webhookCodeScanningAlertReopenedByUserAlertTool() {
        return GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder.builder()
                .name("name")
                .version("version")
                .build();
    }

    static GitHubWebhookCodeScanningAlertReopenedByUserEvent webhookCodeScanningAlertReopenedByUserEvent() {
        return GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder.builder()
                .alert(webhookCodeScanningAlertReopenedByUserAlert())
                .commitOid("commit_oid")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertReopenedEvent webhookCodeScanningAlertReopenedEvent() {
        return GitHubWebhookCodeScanningAlertReopenedEventBuilder.builder()
                .alert(webhookCodeScanningAlertReopenedAlert())
                .commitOid("commit_oid")
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .ref("ref")
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent webhookCodeScanningAlertUpdatedAssignmentEvent() {
        return GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder.builder()
                .alert(webhookCodeScanningAlertAppearedInBranchAlert())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
