package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMergeQueueParametersGroupingStrategyTest
        extends AbstractOpenStringEnumTest<GitHubWebhookMergeQueueParametersGroupingStrategy> {

    GitHubWebhookMergeQueueParametersGroupingStrategyTest() {
        super(
                GitHubWebhookMergeQueueParametersGroupingStrategy.class,
                GitHubWebhookMergeQueueParametersGroupingStrategy::of,
                GitHubWebhookMergeQueueParametersGroupingStrategy::value,
                "unknown-value",
                GitHubWebhookMergeQueueParametersGroupingStrategy.UNRECOGNIZED);
    }
}
