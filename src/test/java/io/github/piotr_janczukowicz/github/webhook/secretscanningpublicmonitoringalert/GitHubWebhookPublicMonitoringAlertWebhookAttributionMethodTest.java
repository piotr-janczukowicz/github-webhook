package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPublicMonitoringAlertWebhookAttributionMethodTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod> {

    GitHubWebhookPublicMonitoringAlertWebhookAttributionMethodTest() {
        super(
                GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod.class,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod::of,
                GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod::value,
                "unknown-value",
                GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod.UNRECOGNIZED);
    }
}
