package io.github.piotr_janczukowicz.github.webhook.checkrun;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CheckRunCatalogFixturesTest {

    @Test
    void webhookCheckRun_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRun fixture = CheckRunCatalogFixtures.webhookCheckRun();

        assertThat(GitHubWebhookCheckRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunCheckSuite_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunCheckSuite fixture = CheckRunCatalogFixtures.webhookCheckRunCheckSuite();

        assertThat(GitHubWebhookCheckRunCheckSuiteBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunCompletedEvent fixture = CheckRunCatalogFixtures.webhookCheckRunCompletedEvent();

        assertThat(GitHubWebhookCheckRunCompletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunCreatedEvent fixture = CheckRunCatalogFixtures.webhookCheckRunCreatedEvent();

        assertThat(GitHubWebhookCheckRunCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunOutput_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunOutput fixture = CheckRunCatalogFixtures.webhookCheckRunOutput();

        assertThat(GitHubWebhookCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunRequestedActionEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunRequestedActionEvent fixture =
                CheckRunCatalogFixtures.webhookCheckRunRequestedActionEvent();

        assertThat(GitHubWebhookCheckRunRequestedActionEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunRequestedActionValue_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunRequestedActionValue fixture =
                CheckRunCatalogFixtures.webhookCheckRunRequestedActionValue();

        assertThat(GitHubWebhookCheckRunRequestedActionValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckRunRerequestedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckRunRerequestedEvent fixture = CheckRunCatalogFixtures.webhookCheckRunRerequestedEvent();

        assertThat(GitHubWebhookCheckRunRerequestedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeOfConduct_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeOfConduct fixture = CheckRunCatalogFixtures.webhookCodeOfConduct();

        assertThat(GitHubWebhookCodeOfConductBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookDeployment_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDeployment fixture = CheckRunCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookMinimalRepository_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMinimalRepository fixture = CheckRunCatalogFixtures.webhookMinimalRepository();

        assertThat(GitHubWebhookMinimalRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookMinimalRepositoryLicense_shouldEqualItsBuilderCopy() {
        final GitHubWebhookMinimalRepositoryLicense fixture = CheckRunCatalogFixtures.webhookMinimalRepositoryLicense();

        assertThat(GitHubWebhookMinimalRepositoryLicenseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
