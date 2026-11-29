package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssuesFieldAddedIssueFieldFieldTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssuesFieldAddedIssueFieldFieldType> {

    GitHubWebhookIssuesFieldAddedIssueFieldFieldTypeTest() {
        super(
                GitHubWebhookIssuesFieldAddedIssueFieldFieldType.class,
                GitHubWebhookIssuesFieldAddedIssueFieldFieldType::of,
                GitHubWebhookIssuesFieldAddedIssueFieldFieldType::value,
                "unknown-value",
                GitHubWebhookIssuesFieldAddedIssueFieldFieldType.UNRECOGNIZED);
    }
}
