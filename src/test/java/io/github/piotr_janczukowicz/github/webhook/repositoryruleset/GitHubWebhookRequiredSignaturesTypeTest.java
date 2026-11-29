package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRequiredSignaturesTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookRequiredSignaturesType> {

    GitHubWebhookRequiredSignaturesTypeTest() {
        super(
                GitHubWebhookRequiredSignaturesType.class,
                GitHubWebhookRequiredSignaturesType::of,
                GitHubWebhookRequiredSignaturesType::value,
                "unknown-value",
                GitHubWebhookRequiredSignaturesType.UNRECOGNIZED);
    }
}
