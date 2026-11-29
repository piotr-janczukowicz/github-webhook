package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookTeamTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookTeamType> {

    GitHubWebhookTeamTypeTest() {
        super(
                GitHubWebhookTeamType.class,
                GitHubWebhookTeamType::of,
                GitHubWebhookTeamType::value,
                "unknown-value",
                GitHubWebhookTeamType.UNRECOGNIZED);
    }
}
