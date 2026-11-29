package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookExemptionRequestMetadataReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookExemptionRequestMetadataReason> {

    GitHubWebhookExemptionRequestMetadataReasonTest() {
        super(
                GitHubWebhookExemptionRequestMetadataReason.class,
                GitHubWebhookExemptionRequestMetadataReason::of,
                GitHubWebhookExemptionRequestMetadataReason::value,
                "unknown-value",
                GitHubWebhookExemptionRequestMetadataReason.UNRECOGNIZED);
    }
}
