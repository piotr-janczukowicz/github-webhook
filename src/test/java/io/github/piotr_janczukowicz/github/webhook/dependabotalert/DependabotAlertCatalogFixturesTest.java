package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependabotAlertCatalogFixturesTest {

    @Test
    void webhookDependabotAlertAssigneesChangedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertAssigneesChangedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertAssigneesChangedEvent();

        assertThat(GitHubWebhookDependabotAlertAssigneesChangedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertAutoDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertAutoDismissedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertAutoDismissedEvent();

        assertThat(GitHubWebhookDependabotAlertAutoDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertAutoReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertAutoReopenedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertAutoReopenedEvent();

        assertThat(GitHubWebhookDependabotAlertAutoReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertCreatedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertCreatedEvent();

        assertThat(GitHubWebhookDependabotAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertDismissalRequest_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertDismissalRequest fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertDismissalRequest();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertDismissalRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertDismissalRequestRequester fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertDismissalRequestRequester();

        assertThat(GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertDismissedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertDismissedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertDismissedEvent();

        assertThat(GitHubWebhookDependabotAlertDismissedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlert fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlert();

        assertThat(GitHubWebhookDependabotAlertFixedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertDependency_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertDependency fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertDependency();

        assertThat(GitHubWebhookDependabotAlertFixedAlertDependencyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertReachability_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertReachability fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertReachability();

        assertThat(GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertSecurityAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisory();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertSecurityAdvisoryEpss_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertSecurityAdvisoryEpss();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedAlertSecurityVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedAlertSecurityVulnerability();

        assertThat(GitHubWebhookDependabotAlertFixedAlertSecurityVulnerabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertFixedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertFixedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertFixedEvent();

        assertThat(GitHubWebhookDependabotAlertFixedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertReintroducedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertReintroducedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertReintroducedEvent();

        assertThat(GitHubWebhookDependabotAlertReintroducedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertReopenedEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertReopenedEvent();

        assertThat(GitHubWebhookDependabotAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertWithdrawnAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertWithdrawnAlert fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlert();

        assertThat(GitHubWebhookDependabotAlertWithdrawnAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertWithdrawnAlertDependency_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertWithdrawnAlertDependency fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlertDependency();

        assertThat(GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertWithdrawnAlertSecurityAdvisory_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnAlertSecurityAdvisory();

        assertThat(GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookDependabotAlertWithdrawnEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookDependabotAlertWithdrawnEvent fixture =
                DependabotAlertCatalogFixtures.webhookDependabotAlertWithdrawnEvent();

        assertThat(GitHubWebhookDependabotAlertWithdrawnEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
