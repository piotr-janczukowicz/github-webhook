package io.github.piotr_janczukowicz.github.webhook.checkrun;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CheckRunCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunIsCopied() {
        final GitHubWebhookCheckRun fixture = CheckRunCatalogFixtures.webhookCheckRun();

        assertThat(GitHubWebhookCheckRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunCheckSuiteIsCopied() {
        final GitHubWebhookCheckRunCheckSuite fixture = CheckRunCatalogFixtures.webhookCheckRunCheckSuite();

        assertThat(GitHubWebhookCheckRunCheckSuiteBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunCompletedEventIsCopied() {
        final GitHubWebhookCheckRunCompletedEvent fixture = CheckRunCatalogFixtures.webhookCheckRunCompletedEvent();

        assertThat(GitHubWebhookCheckRunCompletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunCreatedEventIsCopied() {
        final GitHubWebhookCheckRunCreatedEvent fixture = CheckRunCatalogFixtures.webhookCheckRunCreatedEvent();

        assertThat(GitHubWebhookCheckRunCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunOutputIsCopied() {
        final GitHubWebhookCheckRunOutput fixture = CheckRunCatalogFixtures.webhookCheckRunOutput();

        assertThat(GitHubWebhookCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunRequestedActionEventIsCopied() {
        final GitHubWebhookCheckRunRequestedActionEvent fixture =
                CheckRunCatalogFixtures.webhookCheckRunRequestedActionEvent();

        assertThat(GitHubWebhookCheckRunRequestedActionEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunRequestedActionValueIsCopied() {
        final GitHubWebhookCheckRunRequestedActionValue fixture =
                CheckRunCatalogFixtures.webhookCheckRunRequestedActionValue();

        assertThat(GitHubWebhookCheckRunRequestedActionValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckRunRerequestedEventIsCopied() {
        final GitHubWebhookCheckRunRerequestedEvent fixture = CheckRunCatalogFixtures.webhookCheckRunRerequestedEvent();

        assertThat(GitHubWebhookCheckRunRerequestedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeOfConductIsCopied() {
        final GitHubWebhookCodeOfConduct fixture = CheckRunCatalogFixtures.webhookCodeOfConduct();

        assertThat(GitHubWebhookCodeOfConductBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentIsCopied() {
        final GitHubWebhookDeployment fixture = CheckRunCatalogFixtures.webhookDeployment();

        assertThat(GitHubWebhookDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMinimalRepositoryIsCopied() {
        final GitHubWebhookMinimalRepository fixture = CheckRunCatalogFixtures.webhookMinimalRepository();

        assertThat(GitHubWebhookMinimalRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMinimalRepositoryLicenseIsCopied() {
        final GitHubWebhookMinimalRepositoryLicense fixture = CheckRunCatalogFixtures.webhookMinimalRepositoryLicense();

        assertThat(GitHubWebhookMinimalRepositoryLicenseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
