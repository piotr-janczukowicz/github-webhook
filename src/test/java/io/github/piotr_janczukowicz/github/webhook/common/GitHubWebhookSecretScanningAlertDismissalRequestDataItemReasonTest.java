package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningAlertDismissalRequestDataItemReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason> {

    GitHubWebhookSecretScanningAlertDismissalRequestDataItemReasonTest() {
        super(
                GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason.class,
                GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason::of,
                GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason::value,
                "unknown-value",
                GitHubWebhookSecretScanningAlertDismissalRequestDataItemReason.UNRECOGNIZED);
    }
}
