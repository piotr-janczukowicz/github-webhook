package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertReopenedByUserAlertStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertReopenedByUserAlertState> {

    GitHubWebhookCodeScanningAlertReopenedByUserAlertStateTest() {
        super(
                GitHubWebhookCodeScanningAlertReopenedByUserAlertState.class,
                GitHubWebhookCodeScanningAlertReopenedByUserAlertState::of,
                GitHubWebhookCodeScanningAlertReopenedByUserAlertState::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertReopenedByUserAlertState.UNRECOGNIZED);
    }
}
