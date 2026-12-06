package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertReopenedAlertDismissedReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason> {

    GitHubWebhookCodeScanningAlertReopenedAlertDismissedReasonTest() {
        super(
                GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason.class,
                GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason::of,
                GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason.UNRECOGNIZED);
    }
}
