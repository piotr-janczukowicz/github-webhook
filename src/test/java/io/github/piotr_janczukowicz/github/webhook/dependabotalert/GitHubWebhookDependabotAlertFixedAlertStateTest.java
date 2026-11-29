package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertState> {

    GitHubWebhookDependabotAlertFixedAlertStateTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertState.class,
                GitHubWebhookDependabotAlertFixedAlertState::of,
                GitHubWebhookDependabotAlertFixedAlertState::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertState.UNRECOGNIZED);
    }
}
