package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookLicenseComplianceAlertClosureRequestDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookLicenseComplianceAlertClosureRequestDataType> {

    GitHubWebhookLicenseComplianceAlertClosureRequestDataTypeTest() {
        super(
                GitHubWebhookLicenseComplianceAlertClosureRequestDataType.class,
                GitHubWebhookLicenseComplianceAlertClosureRequestDataType::of,
                GitHubWebhookLicenseComplianceAlertClosureRequestDataType::value,
                "unknown-value",
                GitHubWebhookLicenseComplianceAlertClosureRequestDataType.UNRECOGNIZED);
    }
}
