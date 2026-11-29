package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookTeamNotificationSettingTest
        extends AbstractOpenStringEnumTest<GitHubWebhookTeamNotificationSetting> {

    GitHubWebhookTeamNotificationSettingTest() {
        super(
                GitHubWebhookTeamNotificationSetting.class,
                GitHubWebhookTeamNotificationSetting::of,
                GitHubWebhookTeamNotificationSetting::value,
                "unknown-value",
                GitHubWebhookTeamNotificationSetting.UNRECOGNIZED);
    }
}
