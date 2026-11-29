package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCopilotCodeReviewTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookCopilotCodeReviewType> {

    GitHubWebhookCopilotCodeReviewTypeTest() {
        super(
                GitHubWebhookCopilotCodeReviewType.class,
                GitHubWebhookCopilotCodeReviewType::of,
                GitHubWebhookCopilotCodeReviewType::value,
                "unknown-value",
                GitHubWebhookCopilotCodeReviewType.UNRECOGNIZED);
    }
}
