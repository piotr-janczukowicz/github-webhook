package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPullRequestAutoMergeMergeMethodTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPullRequestAutoMergeMergeMethod> {

    GitHubWebhookPullRequestAutoMergeMergeMethodTest() {
        super(
                GitHubWebhookPullRequestAutoMergeMergeMethod.class,
                GitHubWebhookPullRequestAutoMergeMergeMethod::of,
                GitHubWebhookPullRequestAutoMergeMergeMethod::value,
                "unknown-value",
                GitHubWebhookPullRequestAutoMergeMergeMethod.UNRECOGNIZED);
    }
}
