package io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookDismissalRequestSecretScanningCompletedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenExemptionRequestIsNull() {
        final GitHubWebhookDismissalRequestSecretScanningCompletedEventBuilder builder =
                GitHubWebhookDismissalRequestSecretScanningCompletedEventBuilder.builder(
                                DismissalRequestSecretScanningCatalogFixtures
                                        .webhookDismissalRequestSecretScanningCompletedEvent())
                        .exemptionRequest(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exemptionRequest");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookDismissalRequestSecretScanningCompletedEventBuilder builder =
                GitHubWebhookDismissalRequestSecretScanningCompletedEventBuilder.builder(
                                DismissalRequestSecretScanningCatalogFixtures
                                        .webhookDismissalRequestSecretScanningCompletedEvent())
                        .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
