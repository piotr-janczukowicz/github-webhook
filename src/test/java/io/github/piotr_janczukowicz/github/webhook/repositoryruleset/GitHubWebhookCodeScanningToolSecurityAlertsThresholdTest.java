package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningToolSecurityAlertsThresholdTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningToolSecurityAlertsThreshold> {

    GitHubWebhookCodeScanningToolSecurityAlertsThresholdTest() {
        super(
                GitHubWebhookCodeScanningToolSecurityAlertsThreshold.class,
                GitHubWebhookCodeScanningToolSecurityAlertsThreshold::of,
                GitHubWebhookCodeScanningToolSecurityAlertsThreshold::value,
                "unknown-value",
                GitHubWebhookCodeScanningToolSecurityAlertsThreshold.UNRECOGNIZED);
    }
}
