package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent> {

    GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent.class,
                GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent::of,
                GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookIssuesEditedIssuePerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
