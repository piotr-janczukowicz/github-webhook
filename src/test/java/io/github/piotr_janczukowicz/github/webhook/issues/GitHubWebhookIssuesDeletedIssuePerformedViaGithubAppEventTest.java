package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent> {

    GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent.class,
                GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent::of,
                GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookIssuesDeletedIssuePerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
