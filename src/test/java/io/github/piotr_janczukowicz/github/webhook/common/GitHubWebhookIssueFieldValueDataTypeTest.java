package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueFieldValueDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookIssueFieldValueDataType> {

    GitHubWebhookIssueFieldValueDataTypeTest() {
        super(
                GitHubWebhookIssueFieldValueDataType.class,
                GitHubWebhookIssueFieldValueDataType::of,
                GitHubWebhookIssueFieldValueDataType::value,
                "unknown-value",
                GitHubWebhookIssueFieldValueDataType.UNRECOGNIZED);
    }
}
