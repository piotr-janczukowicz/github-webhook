package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRequiredDeploymentsTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRequiredDeploymentsType> {

    GitHubWebhookRequiredDeploymentsTypeTest() {
        super(
                GitHubWebhookRequiredDeploymentsType.class,
                GitHubWebhookRequiredDeploymentsType::of,
                GitHubWebhookRequiredDeploymentsType::value,
                "unknown-value",
                GitHubWebhookRequiredDeploymentsType.UNRECOGNIZED);
    }
}
