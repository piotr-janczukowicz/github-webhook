package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookAppPermissionsProfileTest extends AbstractOpenStringEnumTest<GitHubWebhookAppPermissionsProfile> {

    GitHubWebhookAppPermissionsProfileTest() {
        super(
                GitHubWebhookAppPermissionsProfile.class,
                GitHubWebhookAppPermissionsProfile::of,
                GitHubWebhookAppPermissionsProfile::value,
                "unknown-value",
                GitHubWebhookAppPermissionsProfile.UNRECOGNIZED);
    }
}
