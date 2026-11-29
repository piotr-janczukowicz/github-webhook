package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertCreatedAlertStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertCreatedAlertState> {

    GitHubWebhookCodeScanningAlertCreatedAlertStateTest() {
        super(
                GitHubWebhookCodeScanningAlertCreatedAlertState.class,
                GitHubWebhookCodeScanningAlertCreatedAlertState::of,
                GitHubWebhookCodeScanningAlertCreatedAlertState::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertCreatedAlertState.UNRECOGNIZED);
    }
}
