package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningScanCompletedTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningScanCompletedType> {

    GitHubWebhookSecretScanningScanCompletedTypeTest() {
        super(
                GitHubWebhookSecretScanningScanCompletedType.class,
                GitHubWebhookSecretScanningScanCompletedType::of,
                GitHubWebhookSecretScanningScanCompletedType::value,
                "unknown-value",
                GitHubWebhookSecretScanningScanCompletedType.UNRECOGNIZED);
    }
}
