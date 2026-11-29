package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningToolAlertsThresholdTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningToolAlertsThreshold> {

    GitHubWebhookCodeScanningToolAlertsThresholdTest() {
        super(
                GitHubWebhookCodeScanningToolAlertsThreshold.class,
                GitHubWebhookCodeScanningToolAlertsThreshold::of,
                GitHubWebhookCodeScanningToolAlertsThreshold::value,
                "unknown-value",
                GitHubWebhookCodeScanningToolAlertsThreshold.UNRECOGNIZED);
    }
}
