package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassificationTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification> {

    GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassificationTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification.class,
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification::of,
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification.UNRECOGNIZED);
    }
}
