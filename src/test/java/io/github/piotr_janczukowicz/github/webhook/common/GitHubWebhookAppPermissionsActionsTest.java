package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookAppPermissionsActionsTest extends AbstractOpenStringEnumTest<GitHubWebhookAppPermissionsActions> {

    GitHubWebhookAppPermissionsActionsTest() {
        super(
                GitHubWebhookAppPermissionsActions.class,
                GitHubWebhookAppPermissionsActions::of,
                GitHubWebhookAppPermissionsActions::value,
                "unknown-value",
                GitHubWebhookAppPermissionsActions.UNRECOGNIZED);
    }
}
