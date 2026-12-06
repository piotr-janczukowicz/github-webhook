package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAdvisoryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryPublishedEventIsCopied() {
        final GitHubWebhookSecurityAdvisoryPublishedEvent fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryPublishedEvent();

        assertThat(GitHubWebhookSecurityAdvisoryPublishedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedEventIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedEvent fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedEvent();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisory();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerabilityIsCopied() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability();

        assertThat(GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryWithdrawnEventIsCopied() {
        final GitHubWebhookSecurityAdvisoryWithdrawnEvent fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryWithdrawnEvent();

        assertThat(GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryIsCopied() {
        final GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory fixture =
                SecurityAdvisoryCatalogFixtures.webhookSecurityAdvisoryWithdrawnSecurityAdvisory();

        assertThat(GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
