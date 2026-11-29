package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookReviewerTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookReviewerType> {

    GitHubWebhookReviewerTypeTest() {
        super(
                GitHubWebhookReviewerType.class,
                GitHubWebhookReviewerType::of,
                GitHubWebhookReviewerType::value,
                "unknown-value",
                GitHubWebhookReviewerType.UNRECOGNIZED);
    }
}
