package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningPushProtectionExemptionRequestDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType> {

    GitHubWebhookSecretScanningPushProtectionExemptionRequestDataTypeTest() {
        super(
                GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType.class,
                GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType::of,
                GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType::value,
                "unknown-value",
                GitHubWebhookSecretScanningPushProtectionExemptionRequestDataType.UNRECOGNIZED);
    }
}
