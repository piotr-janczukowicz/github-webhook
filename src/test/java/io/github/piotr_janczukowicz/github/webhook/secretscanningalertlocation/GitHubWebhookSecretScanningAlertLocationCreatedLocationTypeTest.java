package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningAlertLocationCreatedLocationTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningAlertLocationCreatedLocationType> {

    GitHubWebhookSecretScanningAlertLocationCreatedLocationTypeTest() {
        super(
                GitHubWebhookSecretScanningAlertLocationCreatedLocationType.class,
                GitHubWebhookSecretScanningAlertLocationCreatedLocationType::of,
                GitHubWebhookSecretScanningAlertLocationCreatedLocationType::value,
                "unknown-value",
                GitHubWebhookSecretScanningAlertLocationCreatedLocationType.UNRECOGNIZED);
    }
}
