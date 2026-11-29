package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookLicenseComplianceScanningTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookLicenseComplianceScanningType> {

    GitHubWebhookLicenseComplianceScanningTypeTest() {
        super(
                GitHubWebhookLicenseComplianceScanningType.class,
                GitHubWebhookLicenseComplianceScanningType::of,
                GitHubWebhookLicenseComplianceScanningType::value,
                "unknown-value",
                GitHubWebhookLicenseComplianceScanningType.UNRECOGNIZED);
    }
}
