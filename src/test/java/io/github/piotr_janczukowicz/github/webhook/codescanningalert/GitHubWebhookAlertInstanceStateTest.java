package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookAlertInstanceStateTest extends AbstractOpenStringEnumTest<GitHubWebhookAlertInstanceState> {

    GitHubWebhookAlertInstanceStateTest() {
        super(
                GitHubWebhookAlertInstanceState.class,
                GitHubWebhookAlertInstanceState::of,
                GitHubWebhookAlertInstanceState::value,
                "unknown-value",
                GitHubWebhookAlertInstanceState.UNRECOGNIZED);
    }
}
