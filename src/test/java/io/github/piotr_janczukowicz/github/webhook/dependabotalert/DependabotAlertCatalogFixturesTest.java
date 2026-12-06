package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependabotAlertCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertAssigneesChangedEventIsCopied() {
        final GitHubWebhookDependabotAlertAssigneesChangedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertAssigneesChangedEvent();

        assertThat(GitHubWebhookDependabotAlertAssigneesChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertAutoDismissedEventIsCopied() {
        final GitHubWebhookDependabotAlertAutoDismissedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertAutoDismissedEvent();

        assertThat(GitHubWebhookDependabotAlertAutoDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertAutoReopenedEventIsCopied() {
        final GitHubWebhookDependabotAlertAutoReopenedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertAutoReopenedEvent();

        assertThat(GitHubWebhookDependabotAlertAutoReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertCreatedEventIsCopied() {
        final GitHubWebhookDependabotAlertCreatedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertCreatedEvent();

        assertThat(GitHubWebhookDependabotAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertDismissalRequestIsCopied() {
        final GitHubWebhookDependabotAlertDismissalRequest fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertDismissalRequest();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertDismissalRequestRequesterIsCopied() {
        final GitHubWebhookDependabotAlertDismissalRequestRequester fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertDismissalRequestRequester();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertDismissedEventIsCopied() {
        final GitHubWebhookDependabotAlertDismissedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertDismissedEvent();

        assertThat(GitHubWebhookDependabotAlertDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlert fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlert();

        assertThat(GitHubWebhookDependabotAlertFixedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertDependencyIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertDependency fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertDependency();

        assertThat(GitHubWebhookDependabotAlertFixedAlertDependencyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertReachabilityIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertReachability fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertReachability();

        assertThat(GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertSecurityAdvisoryIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisory();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisoryEpss();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedAlertSecurityVulnerabilityIsCopied() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertSecurityVulnerability();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertFixedEventIsCopied() {
        final GitHubWebhookDependabotAlertFixedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedEvent();

        assertThat(GitHubWebhookDependabotAlertFixedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertReintroducedEventIsCopied() {
        final GitHubWebhookDependabotAlertReintroducedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertReintroducedEvent();

        assertThat(GitHubWebhookDependabotAlertReintroducedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertReopenedEventIsCopied() {
        final GitHubWebhookDependabotAlertReopenedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertReopenedEvent();

        assertThat(GitHubWebhookDependabotAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertWithdrawnAlertIsCopied() {
        final GitHubWebhookDependabotAlertWithdrawnAlert fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlert();

        assertThat(GitHubWebhookDependabotAlertWithdrawnAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertWithdrawnAlertDependencyIsCopied() {
        final GitHubWebhookDependabotAlertWithdrawnAlertDependency fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlertDependency();

        assertThat(GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryIsCopied() {
        final GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlertSecurityAdvisory();

        assertThat(GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDependabotAlertWithdrawnEventIsCopied() {
        final GitHubWebhookDependabotAlertWithdrawnEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnEvent();

        assertThat(GitHubWebhookDependabotAlertWithdrawnEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
