package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueTitleUrlIsNull() {
        final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder builder =
                GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrlBuilder.builder(
                                SecretScanningPublicMonitoringAlertCatalogFixtures
                                        .webhookPublicMonitoringAlertWebhookAttributionIssueTitleIssueTitleUrl())
                        .issueTitleUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueTitleUrl");
    }
}
