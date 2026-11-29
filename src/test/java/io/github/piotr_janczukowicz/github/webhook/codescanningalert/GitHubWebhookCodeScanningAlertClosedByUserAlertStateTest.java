package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertClosedByUserAlertStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertClosedByUserAlertState> {

    GitHubWebhookCodeScanningAlertClosedByUserAlertStateTest() {
        super(
                GitHubWebhookCodeScanningAlertClosedByUserAlertState.class,
                GitHubWebhookCodeScanningAlertClosedByUserAlertState::of,
                GitHubWebhookCodeScanningAlertClosedByUserAlertState::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertClosedByUserAlertState.UNRECOGNIZED);
    }
}
