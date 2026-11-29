package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason> {

    GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReasonTest() {
        super(
                GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.class,
                GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason::of,
                GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason.UNRECOGNIZED);
    }
}
