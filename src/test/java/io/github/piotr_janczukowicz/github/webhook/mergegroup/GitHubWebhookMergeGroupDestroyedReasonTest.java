package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMergeGroupDestroyedReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookMergeGroupDestroyedReason> {

    GitHubWebhookMergeGroupDestroyedReasonTest() {
        super(
                GitHubWebhookMergeGroupDestroyedReason.class,
                GitHubWebhookMergeGroupDestroyedReason::of,
                GitHubWebhookMergeGroupDestroyedReason::value,
                "unknown-value",
                GitHubWebhookMergeGroupDestroyedReason.UNRECOGNIZED);
    }
}
