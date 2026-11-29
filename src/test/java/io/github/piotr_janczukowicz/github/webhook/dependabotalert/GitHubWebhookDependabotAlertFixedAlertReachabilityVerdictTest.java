package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertReachabilityVerdictTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict> {

    GitHubWebhookDependabotAlertFixedAlertReachabilityVerdictTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict.class,
                GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict::of,
                GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict.UNRECOGNIZED);
    }
}
