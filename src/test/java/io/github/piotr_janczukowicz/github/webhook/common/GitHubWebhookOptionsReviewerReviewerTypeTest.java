package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookOptionsReviewerReviewerTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookOptionsReviewerReviewerType> {

    GitHubWebhookOptionsReviewerReviewerTypeTest() {
        super(
                GitHubWebhookOptionsReviewerReviewerType.class,
                GitHubWebhookOptionsReviewerReviewerType::of,
                GitHubWebhookOptionsReviewerReviewerType::value,
                "unknown-value",
                GitHubWebhookOptionsReviewerReviewerType.UNRECOGNIZED);
    }
}
