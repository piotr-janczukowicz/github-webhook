package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAndAnalysisCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeOfConductSimpleIsCopied() {
        final GitHubWebhookCodeOfConductSimple fixture =
                SecurityAndAnalysisCatalogFixtures.webhookCodeOfConductSimple();

        assertThat(GitHubWebhookCodeOfConductSimpleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFullRepositoryIsCopied() {
        final GitHubWebhookFullRepository fixture = SecurityAndAnalysisCatalogFixtures.webhookFullRepository();

        assertThat(GitHubWebhookFullRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAndAnalysisChangesIsCopied() {
        final GitHubWebhookSecurityAndAnalysisChanges fixture =
                SecurityAndAnalysisCatalogFixtures.webhookSecurityAndAnalysisChanges();

        assertThat(GitHubWebhookSecurityAndAnalysisChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAndAnalysisChangesFromIsCopied() {
        final GitHubWebhookSecurityAndAnalysisChangesFrom fixture =
                SecurityAndAnalysisCatalogFixtures.webhookSecurityAndAnalysisChangesFrom();

        assertThat(GitHubWebhookSecurityAndAnalysisChangesFromBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSecurityAndAnalysisEventIsCopied() {
        final GitHubWebhookSecurityAndAnalysisEvent fixture =
                SecurityAndAnalysisCatalogFixtures.webhookSecurityAndAnalysisEvent();

        assertThat(GitHubWebhookSecurityAndAnalysisEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
