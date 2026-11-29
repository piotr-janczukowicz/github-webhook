package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertFixedAlertStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertFixedAlertState> {

    GitHubWebhookCodeScanningAlertFixedAlertStateTest() {
        super(
                GitHubWebhookCodeScanningAlertFixedAlertState.class,
                GitHubWebhookCodeScanningAlertFixedAlertState::of,
                GitHubWebhookCodeScanningAlertFixedAlertState::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertFixedAlertState.UNRECOGNIZED);
    }
}
