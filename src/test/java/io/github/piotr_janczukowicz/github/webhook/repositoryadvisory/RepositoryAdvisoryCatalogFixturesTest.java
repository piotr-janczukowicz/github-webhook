package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryAdvisoryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryPublishedEventIsCopied() {
        final GitHubWebhookRepositoryAdvisoryPublishedEvent fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryPublishedEvent();

        assertThat(GitHubWebhookRepositoryAdvisoryPublishedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedEventIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedEvent fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedEvent();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedRepositoryAdvisoryIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisory();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackageIsCopied() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage fixture =
                RepositoryAdvisoryCatalogFixtures
                        .webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSimpleRepositoryIsCopied() {
        final GitHubWebhookSimpleRepository fixture = RepositoryAdvisoryCatalogFixtures.webhookSimpleRepository();

        assertThat(GitHubWebhookSimpleRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamIsCopied() {
        final GitHubWebhookTeam fixture = RepositoryAdvisoryCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamPermissionsIsCopied() {
        final GitHubWebhookTeamPermissions fixture = RepositoryAdvisoryCatalogFixtures.webhookTeamPermissions();

        assertThat(GitHubWebhookTeamPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
