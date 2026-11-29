package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAlertFixedAlertRuleSeverityTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity> {

    GitHubWebhookCodeScanningAlertFixedAlertRuleSeverityTest() {
        super(
                GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity.class,
                GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity::of,
                GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity::value,
                "unknown-value",
                GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity.UNRECOGNIZED);
    }
}
