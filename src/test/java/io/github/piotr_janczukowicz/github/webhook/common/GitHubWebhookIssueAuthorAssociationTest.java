package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueAuthorAssociationTest extends AbstractOpenStringEnumTest<GitHubWebhookIssueAuthorAssociation> {

    GitHubWebhookIssueAuthorAssociationTest() {
        super(
                GitHubWebhookIssueAuthorAssociation.class,
                GitHubWebhookIssueAuthorAssociation::of,
                GitHubWebhookIssueAuthorAssociation::value,
                "unknown-value",
                GitHubWebhookIssueAuthorAssociation.UNRECOGNIZED);
    }
}
