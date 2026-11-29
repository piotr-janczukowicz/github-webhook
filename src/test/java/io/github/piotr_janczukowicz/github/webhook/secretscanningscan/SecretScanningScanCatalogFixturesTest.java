package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningScanCatalogFixturesTest {

    @Test
    void webhookSecretScanningScanCompletedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSecretScanningScanCompletedEvent fixture =
                SecretScanningScanCatalogFixtures.webhookSecretScanningScanCompletedEvent();

        assertThat(GitHubWebhookSecretScanningScanCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
