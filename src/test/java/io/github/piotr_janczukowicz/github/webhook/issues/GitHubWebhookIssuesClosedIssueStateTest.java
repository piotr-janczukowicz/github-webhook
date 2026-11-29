package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesClosedIssueStateTest extends AbstractOpenStringEnumTest<GitHubWebhookIssuesClosedIssueState> {

    GitHubWebhookIssuesClosedIssueStateTest() {
        super(
                GitHubWebhookIssuesClosedIssueState.class,
                GitHubWebhookIssuesClosedIssueState::of,
                GitHubWebhookIssuesClosedIssueState::value,
                "unknown-value",
                GitHubWebhookIssuesClosedIssueState.UNRECOGNIZED);
    }
}
