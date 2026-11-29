package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningAlertDismissalRequestDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningAlertDismissalRequestDataType> {

    GitHubWebhookSecretScanningAlertDismissalRequestDataTypeTest() {
        super(
                GitHubWebhookSecretScanningAlertDismissalRequestDataType.class,
                GitHubWebhookSecretScanningAlertDismissalRequestDataType::of,
                GitHubWebhookSecretScanningAlertDismissalRequestDataType::value,
                "unknown-value",
                GitHubWebhookSecretScanningAlertDismissalRequestDataType.UNRECOGNIZED);
    }
}
