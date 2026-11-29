package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertReachabilityReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertReachabilityReason> {

    GitHubWebhookDependabotAlertFixedAlertReachabilityReasonTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertReachabilityReason.class,
                GitHubWebhookDependabotAlertFixedAlertReachabilityReason::of,
                GitHubWebhookDependabotAlertFixedAlertReachabilityReason::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertReachabilityReason.UNRECOGNIZED);
    }
}
