package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEventTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent> {

    GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEventTest() {
        super(
                GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent.class,
                GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent::of,
                GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent::value,
                "unknown-value",
                GitHubWebhookIssueCommentCreatedIssuePerformedViaGithubAppEvent.UNRECOGNIZED);
    }
}
