package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class SecurityAdvisoryCatalogFixtures {

    private SecurityAdvisoryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookSecurityAdvisoryPublishedEvent webhookSecurityAdvisoryPublishedEvent() {
        return GitHubWebhookSecurityAdvisoryPublishedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .securityAdvisory(webhookSecurityAdvisoryUpdatedSecurityAdvisory())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecurityAdvisoryUpdatedEvent webhookSecurityAdvisoryUpdatedEvent() {
        return GitHubWebhookSecurityAdvisoryUpdatedEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .securityAdvisory(webhookSecurityAdvisoryUpdatedSecurityAdvisory())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory webhookSecurityAdvisoryUpdatedSecurityAdvisory() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder.builder()
                .cvssSeverities(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities())
                .cwes(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe()))
                .description("description")
                .ghsaId("ghsa_id")
                .identifiers(List.of(webhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier()))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .references(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference()))
                .severity("severity")
                .summary("summary")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .vulnerabilities(List.of(webhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability()))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier
            webhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder.builder()
                .type("type")
                .value("value")
                .build();
    }

    static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability
            webhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability() {
        return GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerabilityBuilder.builder()
                .firstPatchedVersion(CommonCatalogFixtures.webhookAdvisoryVulnerabilityFirstPatchedVersion())
                .packageValue(CommonCatalogFixtures.webhookDependabotAlertFixedAlertDependencyPackage())
                .severity("severity")
                .vulnerableVersionRange("vulnerable_version_range")
                .build();
    }

    static GitHubWebhookSecurityAdvisoryWithdrawnEvent webhookSecurityAdvisoryWithdrawnEvent() {
        return GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder.builder()
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .securityAdvisory(webhookSecurityAdvisoryWithdrawnSecurityAdvisory())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }

    static GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory webhookSecurityAdvisoryWithdrawnSecurityAdvisory() {
        return GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryBuilder.builder()
                .cvssSeverities(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities())
                .cwes(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe()))
                .description("description")
                .ghsaId("ghsa_id")
                .identifiers(List.of(webhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier()))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .references(List.of(CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryReference()))
                .severity("severity")
                .summary("summary")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .vulnerabilities(List.of(webhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability()))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
