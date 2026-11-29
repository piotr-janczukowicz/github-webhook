package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookIssueTypeColorTest extends AbstractOpenStringEnumTest<GitHubWebhookIssueTypeColor> {

    GitHubWebhookIssueTypeColorTest() {
        super(
                GitHubWebhookIssueTypeColor.class,
                GitHubWebhookIssueTypeColor::of,
                GitHubWebhookIssueTypeColor::value,
                "unknown-value",
                GitHubWebhookIssueTypeColor.UNRECOGNIZED);
    }
}
