package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookRepositoryPullRequestCreationPolicyTest
        extends AbstractOpenStringEnumTest<GitHubWebhookRepositoryPullRequestCreationPolicy> {

    GitHubWebhookRepositoryPullRequestCreationPolicyTest() {
        super(
                GitHubWebhookRepositoryPullRequestCreationPolicy.class,
                GitHubWebhookRepositoryPullRequestCreationPolicy::of,
                GitHubWebhookRepositoryPullRequestCreationPolicy::value,
                "unknown-value",
                GitHubWebhookRepositoryPullRequestCreationPolicy.UNRECOGNIZED);
    }
}
