package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookStatusStateTest extends AbstractOpenStringEnumTest<GitHubWebhookStatusState> {

    GitHubWebhookStatusStateTest() {
        super(
                GitHubWebhookStatusState.class,
                GitHubWebhookStatusState::of,
                GitHubWebhookStatusState::value,
                "unknown-value",
                GitHubWebhookStatusState.UNRECOGNIZED);
    }
}
