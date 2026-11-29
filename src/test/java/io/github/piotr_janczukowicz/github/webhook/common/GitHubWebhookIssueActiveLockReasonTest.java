package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueActiveLockReasonTest extends AbstractOpenStringEnumTest<GitHubWebhookIssueActiveLockReason> {

    GitHubWebhookIssueActiveLockReasonTest() {
        super(
                GitHubWebhookIssueActiveLockReason.class,
                GitHubWebhookIssueActiveLockReason::of,
                GitHubWebhookIssueActiveLockReason::value,
                "unknown-value",
                GitHubWebhookIssueActiveLockReason.UNRECOGNIZED);
    }
}
