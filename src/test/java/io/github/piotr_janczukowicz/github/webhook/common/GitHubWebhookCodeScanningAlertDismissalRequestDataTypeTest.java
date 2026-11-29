package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertDismissalRequestDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertDismissalRequestDataType> {

    GitHubWebhookCodeScanningAlertDismissalRequestDataTypeTest() {
        super(
                GitHubWebhookCodeScanningAlertDismissalRequestDataType.class,
                GitHubWebhookCodeScanningAlertDismissalRequestDataType::of,
                GitHubWebhookCodeScanningAlertDismissalRequestDataType::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertDismissalRequestDataType.UNRECOGNIZED);
    }
}
