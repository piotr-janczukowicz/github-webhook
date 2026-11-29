package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverityTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity> {

    GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverityTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity.class,
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity::of,
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity.UNRECOGNIZED);
    }
}
