package io.github.piotr_janczukowicz.github.webhook.secretscanningscan;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningScanCompletedCustomPatternScopeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningScanCompletedCustomPatternScope> {

    GitHubWebhookSecretScanningScanCompletedCustomPatternScopeTest() {
        super(
                GitHubWebhookSecretScanningScanCompletedCustomPatternScope.class,
                GitHubWebhookSecretScanningScanCompletedCustomPatternScope::of,
                GitHubWebhookSecretScanningScanCompletedCustomPatternScope::value,
                "unknown-value",
                GitHubWebhookSecretScanningScanCompletedCustomPatternScope.UNRECOGNIZED);
    }
}
