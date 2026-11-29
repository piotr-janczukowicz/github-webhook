package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueAssigneeTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookIssueAssigneeType> {

    GitHubWebhookIssueAssigneeTypeTest() {
        super(
                GitHubWebhookIssueAssigneeType.class,
                GitHubWebhookIssueAssigneeType::of,
                GitHubWebhookIssueAssigneeType::value,
                "unknown-value",
                GitHubWebhookIssueAssigneeType.UNRECOGNIZED);
    }
}
