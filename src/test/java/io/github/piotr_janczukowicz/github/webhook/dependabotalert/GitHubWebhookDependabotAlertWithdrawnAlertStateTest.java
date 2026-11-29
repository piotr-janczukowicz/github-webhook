package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertWithdrawnAlertStateTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertWithdrawnAlertState> {

    GitHubWebhookDependabotAlertWithdrawnAlertStateTest() {
        super(
                GitHubWebhookDependabotAlertWithdrawnAlertState.class,
                GitHubWebhookDependabotAlertWithdrawnAlertState::of,
                GitHubWebhookDependabotAlertWithdrawnAlertState::value,
                "unknown-value",
                GitHubWebhookDependabotAlertWithdrawnAlertState.UNRECOGNIZED);
    }
}
