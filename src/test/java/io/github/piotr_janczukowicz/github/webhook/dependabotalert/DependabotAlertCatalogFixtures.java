package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class DependabotAlertCatalogFixtures {

    private DependabotAlertCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookDependabotAlertAssigneesChangedEvent webhookDependabotAlertAssigneesChangedEvent() {
        return GitHubWebhookDependabotAlertAssigneesChangedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertAutoDismissedEvent webhookDependabotAlertAutoDismissedEvent() {
        return GitHubWebhookDependabotAlertAutoDismissedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertAutoReopenedEvent webhookDependabotAlertAutoReopenedEvent() {
        return GitHubWebhookDependabotAlertAutoReopenedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertCreatedEvent webhookDependabotAlertCreatedEvent() {
        return GitHubWebhookDependabotAlertCreatedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertDismissalRequest webhookDependabotAlertDismissalRequest() {
        return GitHubWebhookDependabotAlertDismissalRequestBuilder.builder()
                .id(3_000_000_000L)
                .status(GitHubWebhookDependabotAlertDismissalRequestStatus.PENDING)
                .requester(webhookDependabotAlertDismissalRequestRequester())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    static GitHubWebhookDependabotAlertDismissalRequestRequester webhookDependabotAlertDismissalRequestRequester() {
        return GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .build();
    }

    static GitHubWebhookDependabotAlertDismissedEvent webhookDependabotAlertDismissedEvent() {
        return GitHubWebhookDependabotAlertDismissedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertFixedAlert webhookDependabotAlertFixedAlert() {
        return GitHubWebhookDependabotAlertFixedAlertBuilder.builder()
                .number(1)
                .state(GitHubWebhookDependabotAlertFixedAlertState.AUTO_DISMISSED)
                .dependency(webhookDependabotAlertFixedAlertDependency())
                .securityAdvisory(webhookDependabotAlertFixedAlertSecurityAdvisory())
                .securityVulnerability(webhookDependabotAlertFixedAlertSecurityVulnerability())
                .url("url")
                .htmlUrl("html_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.webhookSimpleUser())
                .dismissedReason(GitHubWebhookDependabotAlertFixedAlertDismissedReason.FIX_STARTED)
                .dismissedComment("dismissed_comment")
                .fixedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .autoDismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissalRequest(webhookDependabotAlertDismissalRequest())
                .assignees(List.of(CommonCatalogFixtures.webhookSimpleUser()))
                .reachability(webhookDependabotAlertFixedAlertReachability())
                .build();
    }

    static GitHubWebhookDependabotAlertFixedAlertDependency webhookDependabotAlertFixedAlertDependency() {
        return GitHubWebhookDependabotAlertFixedAlertDependencyBuilder.builder()
                .packageValue(CommonCatalogFixtures.webhookDependabotAlertFixedAlertDependencyPackage())
                .manifestPath("manifest_path")
                .versionRequirement("version_requirement")
                .scope(GitHubWebhookDependabotAlertFixedAlertDependencyScope.DEVELOPMENT)
                .relationship(GitHubWebhookDependabotAlertFixedAlertDependencyRelationship.UNKNOWN)
                .build();
    }

    static GitHubWebhookDependabotAlertFixedAlertReachability webhookDependabotAlertFixedAlertReachability() {
        return GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder.builder()
                .verdict(GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict.REACHABLE)
                .reason(GitHubWebhookDependabotAlertFixedAlertReachabilityReason.UNKNOWN)
                .build();
    }

    static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory webhookDependabotAlertFixedAlertSecurityAdvisory() {
        return GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder.builder()
                .ghsaId("ghsa_id")
                .cveId("cve_id")
                .summary("summary")
                .description("description")
                .vulnerabilities(List.of(webhookDependabotAlertFixedAlertSecurityVulnerability()))
                .severity(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity.LOW)
                .classification(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification.GENERAL)
                .cvssSeverities(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities())
                .epss(webhookDependabotAlertFixedAlertSecurityAdvisoryEpss())
                .cwes(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe()))
                .identifiers(
                        List.of(CommonCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier()))
                .references(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference()))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss
            webhookDependabotAlertFixedAlertSecurityAdvisoryEpss() {
        return GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder.builder()
                .percentage(1.5)
                .percentile(1.5)
                .build();
    }

    static GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability
            webhookDependabotAlertFixedAlertSecurityVulnerability() {
        return GitHubWebhookDependabotAlertFixedAlertSecurityVulnerabilityBuilder.builder()
                .packageValue(CommonCatalogFixtures.webhookDependabotAlertFixedAlertDependencyPackage())
                .severity(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity.LOW)
                .vulnerableVersionRange("vulnerable_version_range")
                .firstPatchedVersion(CommonCatalogFixtures.webhookAdvisoryVulnerabilityFirstPatchedVersion())
                .build();
    }

    static GitHubWebhookDependabotAlertFixedEvent webhookDependabotAlertFixedEvent() {
        return GitHubWebhookDependabotAlertFixedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertReintroducedEvent webhookDependabotAlertReintroducedEvent() {
        return GitHubWebhookDependabotAlertReintroducedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertReopenedEvent webhookDependabotAlertReopenedEvent() {
        return GitHubWebhookDependabotAlertReopenedEventBuilder.builder()
                .alert(webhookDependabotAlertFixedAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookDependabotAlertWithdrawnAlert webhookDependabotAlertWithdrawnAlert() {
        return GitHubWebhookDependabotAlertWithdrawnAlertBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .number(1)
                .state(GitHubWebhookDependabotAlertWithdrawnAlertState.WITHDRAWN)
                .dependency(webhookDependabotAlertWithdrawnAlertDependency())
                .securityAdvisory(webhookDependabotAlertWithdrawnAlertSecurityAdvisory())
                .url("url")
                .htmlUrl("html_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookDependabotAlertWithdrawnAlertDependency webhookDependabotAlertWithdrawnAlertDependency() {
        return GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder.builder()
                .packageValue(CommonCatalogFixtures.webhookDependabotAlertFixedAlertDependencyPackage())
                .manifestPath("manifest_path")
                .versionRequirement("version_requirement")
                .scope(GitHubWebhookDependabotAlertFixedAlertDependencyScope.DEVELOPMENT)
                .relationship(GitHubWebhookDependabotAlertFixedAlertDependencyRelationship.UNKNOWN)
                .build();
    }

    static GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory
            webhookDependabotAlertWithdrawnAlertSecurityAdvisory() {
        return GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder.builder()
                .ghsaId("ghsa_id")
                .cveId("cve_id")
                .build();
    }

    static GitHubWebhookDependabotAlertWithdrawnEvent webhookDependabotAlertWithdrawnEvent() {
        return GitHubWebhookDependabotAlertWithdrawnEventBuilder.builder()
                .alert(webhookDependabotAlertWithdrawnAlert())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
