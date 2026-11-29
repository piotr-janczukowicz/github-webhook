package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueStateReasonTest extends AbstractOpenStringEnumTest<GitHubWebhookIssueStateReason> {

    GitHubWebhookIssueStateReasonTest() {
        super(
                GitHubWebhookIssueStateReason.class,
                GitHubWebhookIssueStateReason::of,
                GitHubWebhookIssueStateReason::value,
                "unknown-value",
                GitHubWebhookIssueStateReason.UNRECOGNIZED);
    }
}
