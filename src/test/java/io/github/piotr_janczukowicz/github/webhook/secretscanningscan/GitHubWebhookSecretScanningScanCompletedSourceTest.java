package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningScanCompletedSourceTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningScanCompletedSource> {

    GitHubWebhookSecretScanningScanCompletedSourceTest() {
        super(
                GitHubWebhookSecretScanningScanCompletedSource.class,
                GitHubWebhookSecretScanningScanCompletedSource::of,
                GitHubWebhookSecretScanningScanCompletedSource::value,
                "unknown-value",
                GitHubWebhookSecretScanningScanCompletedSource.UNRECOGNIZED);
    }
}
