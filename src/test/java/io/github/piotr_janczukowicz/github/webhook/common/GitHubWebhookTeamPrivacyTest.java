package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookTeamPrivacyTest extends AbstractOpenStringEnumTest<GitHubWebhookTeamPrivacy> {

    GitHubWebhookTeamPrivacyTest() {
        super(
                GitHubWebhookTeamPrivacy.class,
                GitHubWebhookTeamPrivacy::of,
                GitHubWebhookTeamPrivacy::value,
                "unknown-value",
                GitHubWebhookTeamPrivacy.UNRECOGNIZED);
    }
}
