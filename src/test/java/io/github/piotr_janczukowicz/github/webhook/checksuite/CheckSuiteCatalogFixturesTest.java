package io.github.piotr_janczukowicz.github.webhook.checksuite;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CheckSuiteCatalogFixturesTest {

    @Test
    void webhookApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookApp fixture = CheckSuiteCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteCompletedCheckSuite_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteCompletedCheckSuite fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteCompletedCheckSuite();

        assertThat(GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteCompletedEvent fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteCompletedEvent();

        assertThat(GitHubWebhookCheckSuiteCompletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRequestedCheckSuite_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRequestedCheckSuite fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedCheckSuite();

        assertThat(GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRequestedCheckSuiteApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRequestedCheckSuiteApp fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedCheckSuiteApp();

        assertThat(GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRequestedCheckSuiteAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedCheckSuiteAppPermissions();

        assertThat(GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRequestedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRequestedEvent fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedEvent();

        assertThat(GitHubWebhookCheckSuiteRequestedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRerequestedCheckSuite_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRerequestedCheckSuite fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedCheckSuite();

        assertThat(GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRerequestedCheckSuiteApp_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRerequestedCheckSuiteApp fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedCheckSuiteApp();

        assertThat(GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCheckSuiteRerequestedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCheckSuiteRerequestedEvent fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedEvent();

        assertThat(GitHubWebhookCheckSuiteRerequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
