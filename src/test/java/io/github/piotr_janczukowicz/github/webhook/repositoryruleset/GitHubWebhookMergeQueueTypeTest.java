package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMergeQueueTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookMergeQueueType> {

    GitHubWebhookMergeQueueTypeTest() {
        super(
                GitHubWebhookMergeQueueType.class,
                GitHubWebhookMergeQueueType::of,
                GitHubWebhookMergeQueueType::value,
                "unknown-value",
                GitHubWebhookMergeQueueType.UNRECOGNIZED);
    }
}
