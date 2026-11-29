package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookExemptionRequestRequestTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookExemptionRequestRequestType> {

    GitHubWebhookExemptionRequestRequestTypeTest() {
        super(
                GitHubWebhookExemptionRequestRequestType.class,
                GitHubWebhookExemptionRequestRequestType::of,
                GitHubWebhookExemptionRequestRequestType::value,
                "unknown-value",
                GitHubWebhookExemptionRequestRequestType.UNRECOGNIZED);
    }
}
