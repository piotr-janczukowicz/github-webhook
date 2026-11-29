package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCheckRunStatusTest extends AbstractOpenStringEnumTest<GitHubWebhookCheckRunStatus> {

    GitHubWebhookCheckRunStatusTest() {
        super(
                GitHubWebhookCheckRunStatus.class,
                GitHubWebhookCheckRunStatus::of,
                GitHubWebhookCheckRunStatus::value,
                "unknown-value",
                GitHubWebhookCheckRunStatus.UNRECOGNIZED);
    }
}
