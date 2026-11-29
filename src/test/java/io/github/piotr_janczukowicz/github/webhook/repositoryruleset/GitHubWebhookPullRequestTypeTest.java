package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPullRequestTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookPullRequestType> {

    GitHubWebhookPullRequestTypeTest() {
        super(
                GitHubWebhookPullRequestType.class,
                GitHubWebhookPullRequestType::of,
                GitHubWebhookPullRequestType::value,
                "unknown-value",
                GitHubWebhookPullRequestType.UNRECOGNIZED);
    }
}
