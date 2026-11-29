package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAdvisoryCatalogFixturesTest {

    @Test
    void webhookSecurityAdvisoryPublishedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryPublishedEvent fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryPublishedEvent();

        assertThat(GitHubWebhookSecurityAdvisoryPublishedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedEvent fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedEvent();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisory();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryWithdrawnEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryWithdrawnEvent fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryWithdrawnEvent();

        assertThat(GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSecurityAdvisoryWithdrawnSecurityAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryWithdrawnSecurityAdvisory();

        assertThat(GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
