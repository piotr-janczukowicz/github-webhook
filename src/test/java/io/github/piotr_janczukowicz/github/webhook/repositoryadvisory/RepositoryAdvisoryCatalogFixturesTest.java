package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryAdvisoryCatalogFixturesTest {

    @Test
    void webhookRepositoryAdvisoryPublishedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryPublishedEvent fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryPublishedEvent();

        assertThat(GitHubWebhookRepositoryAdvisoryPublishedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedEvent fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedEvent();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedRepositoryAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisory();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability fixture =
                RepositoryAdvisoryCatalogFixtures.webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage fixture =
                RepositoryAdvisoryCatalogFixtures
                        .webhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackage();

        assertThat(GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerabilityPackageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSimpleRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSimpleRepository fixture = RepositoryAdvisoryCatalogFixtures.webhookSimpleRepository();

        assertThat(GitHubWebhookSimpleRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookTeam_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeam fixture = RepositoryAdvisoryCatalogFixtures.webhookTeam();

        assertThat(GitHubWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookTeamPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookTeamPermissions fixture = RepositoryAdvisoryCatalogFixtures.webhookTeamPermissions();

        assertThat(GitHubWebhookTeamPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
