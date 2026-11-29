package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookExemptionRequestStatusTest extends AbstractOpenStringEnumTest<GitHubWebhookExemptionRequestStatus> {

    GitHubWebhookExemptionRequestStatusTest() {
        super(
                GitHubWebhookExemptionRequestStatus.class,
                GitHubWebhookExemptionRequestStatus::of,
                GitHubWebhookExemptionRequestStatus::value,
                "unknown-value",
                GitHubWebhookExemptionRequestStatus.UNRECOGNIZED);
    }
}
