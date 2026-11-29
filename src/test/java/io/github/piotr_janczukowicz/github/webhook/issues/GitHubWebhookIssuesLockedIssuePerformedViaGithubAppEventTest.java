package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent> {

    GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent.class,
                GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent::of,
                GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookIssuesLockedIssuePerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
