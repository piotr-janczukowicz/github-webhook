package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType> {

    GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierTypeTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType.class,
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType::of,
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifierType.UNRECOGNIZED);
    }
}
