package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent> {

    GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent.class,
                GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent::of,
                GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookIssuesLabeledIssuePerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
