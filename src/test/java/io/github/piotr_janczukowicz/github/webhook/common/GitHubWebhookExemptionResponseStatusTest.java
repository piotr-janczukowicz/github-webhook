package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookExemptionResponseStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookExemptionResponseStatus> {

    GitHubWebhookExemptionResponseStatusTest() {
        super(
                GitHubWebhookExemptionResponseStatus.class,
                GitHubWebhookExemptionResponseStatus::of,
                GitHubWebhookExemptionResponseStatus::value,
                "unknown-value",
                GitHubWebhookExemptionResponseStatus.UNRECOGNIZED);
    }
}
