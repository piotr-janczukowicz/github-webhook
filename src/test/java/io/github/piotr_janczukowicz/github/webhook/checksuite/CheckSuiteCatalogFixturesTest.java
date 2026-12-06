package io.github.piotr_janczukowicz.github.webhook.checksuite;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CheckSuiteCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppIsCopied() {
        final GitHubWebhookApp fixture = CheckSuiteCatalogFixtures.webhookApp();

        assertThat(GitHubWebhookAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteCompletedCheckSuiteIsCopied() {
        final GitHubWebhookCheckSuiteCompletedCheckSuite fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteCompletedCheckSuite();

        assertThat(GitHubWebhookCheckSuiteCompletedCheckSuiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteCompletedEventIsCopied() {
        final GitHubWebhookCheckSuiteCompletedEvent fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteCompletedEvent();

        assertThat(GitHubWebhookCheckSuiteCompletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRequestedCheckSuiteIsCopied() {
        final GitHubWebhookCheckSuiteRequestedCheckSuite fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedCheckSuite();

        assertThat(GitHubWebhookCheckSuiteRequestedCheckSuiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRequestedCheckSuiteAppIsCopied() {
        final GitHubWebhookCheckSuiteRequestedCheckSuiteApp fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedCheckSuiteApp();

        assertThat(GitHubWebhookCheckSuiteRequestedCheckSuiteAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRequestedCheckSuiteAppPermissionsIsCopied() {
        final GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedCheckSuiteAppPermissions();

        assertThat(GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRequestedEventIsCopied() {
        final GitHubWebhookCheckSuiteRequestedEvent fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRequestedEvent();

        assertThat(GitHubWebhookCheckSuiteRequestedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRerequestedCheckSuiteIsCopied() {
        final GitHubWebhookCheckSuiteRerequestedCheckSuite fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedCheckSuite();

        assertThat(GitHubWebhookCheckSuiteRerequestedCheckSuiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRerequestedCheckSuiteAppIsCopied() {
        final GitHubWebhookCheckSuiteRerequestedCheckSuiteApp fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedCheckSuiteApp();

        assertThat(GitHubWebhookCheckSuiteRerequestedCheckSuiteAppBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCheckSuiteRerequestedEventIsCopied() {
        final GitHubWebhookCheckSuiteRerequestedEvent fixture =
                CheckSuiteCatalogFixtures.webhookCheckSuiteRerequestedEvent();

        assertThat(GitHubWebhookCheckSuiteRerequestedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
