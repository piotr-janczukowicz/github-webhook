package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPublicMonitoringAlertWebhookValidityTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPublicMonitoringAlertWebhookValidity> {

    GitHubWebhookPublicMonitoringAlertWebhookValidityTest() {
        super(
                GitHubWebhookPublicMonitoringAlertWebhookValidity.class,
                GitHubWebhookPublicMonitoringAlertWebhookValidity::of,
                GitHubWebhookPublicMonitoringAlertWebhookValidity::value,
                "unknown-value",
                GitHubWebhookPublicMonitoringAlertWebhookValidity.UNRECOGNIZED);
    }
}
