package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningAlertCreatedAlertResolutionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningAlertCreatedAlertResolution> {

    GitHubWebhookSecretScanningAlertCreatedAlertResolutionTest() {
        super(
                GitHubWebhookSecretScanningAlertCreatedAlertResolution.class,
                GitHubWebhookSecretScanningAlertCreatedAlertResolution::of,
                GitHubWebhookSecretScanningAlertCreatedAlertResolution::value,
                "unknown-value",
                GitHubWebhookSecretScanningAlertCreatedAlertResolution.UNRECOGNIZED);
    }
}
