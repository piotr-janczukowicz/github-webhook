package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlTest {

    @Test
    void constructor_shouldRefuseNull_whenDiscussionBodyUrlIsNull() {
        final GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder builder =
                GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder.builder(
                                SecretScanningPublicMonitoringAlertCatalogFixtures
                                        .webhookWebhookAttributionDiscussionBodyDiscussionBodyUrl())
                        .discussionBodyUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("discussionBodyUrl");
    }
}
