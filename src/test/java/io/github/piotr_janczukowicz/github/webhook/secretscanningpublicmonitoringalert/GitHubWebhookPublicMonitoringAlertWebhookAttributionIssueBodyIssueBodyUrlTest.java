package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueBodyUrlIsNull() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder builder =
                GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrlBuilder.builder(
                                SecretScanningPublicMonitoringAlertCatalogFixtures
                                        .webhookPublicMonitoringAlertWebhookAttributionIssueBodyIssueBodyUrl())
                        .issueBodyUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueBodyUrl");
    }
}
