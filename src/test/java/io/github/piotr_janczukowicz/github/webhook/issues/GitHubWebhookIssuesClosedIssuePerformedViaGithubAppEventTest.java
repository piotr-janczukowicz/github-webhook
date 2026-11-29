package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent> {

    GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent.class,
                GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent::of,
                GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookIssuesClosedIssuePerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
