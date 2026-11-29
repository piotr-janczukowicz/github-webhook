package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMergeQueueParametersMergeMethodTest
        extends AbstractOpenStringEnumTest<GitHubWebhookMergeQueueParametersMergeMethod> {

    GitHubWebhookMergeQueueParametersMergeMethodTest() {
        super(
                GitHubWebhookMergeQueueParametersMergeMethod.class,
                GitHubWebhookMergeQueueParametersMergeMethod::of,
                GitHubWebhookMergeQueueParametersMergeMethod::value,
                "unknown-value",
                GitHubWebhookMergeQueueParametersMergeMethod.UNRECOGNIZED);
    }
}
