package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningAlertCreatedAlertSecretCategoryTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory> {

    GitHubWebhookSecretScanningAlertCreatedAlertSecretCategoryTest() {
        super(
                GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory.class,
                GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory::of,
                GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory::value,
                "unknown-value",
                GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory.UNRECOGNIZED);
    }
}
