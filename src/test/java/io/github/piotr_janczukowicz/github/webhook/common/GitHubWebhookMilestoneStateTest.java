package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMilestoneStateTest extends AbstractOpenStringEnumTest<GitHubWebhookMilestoneState> {

    GitHubWebhookMilestoneStateTest() {
        super(
                GitHubWebhookMilestoneState.class,
                GitHubWebhookMilestoneState::of,
                GitHubWebhookMilestoneState::value,
                "unknown-value",
                GitHubWebhookMilestoneState.UNRECOGNIZED);
    }
}
