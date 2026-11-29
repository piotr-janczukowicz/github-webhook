package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookAppPermissionsOrganizationCopilotRequestsTest
        extends AbstractOpenStringEnumTest<GitHubWebhookAppPermissionsOrganizationCopilotRequests> {

    GitHubWebhookAppPermissionsOrganizationCopilotRequestsTest() {
        super(
                GitHubWebhookAppPermissionsOrganizationCopilotRequests.class,
                GitHubWebhookAppPermissionsOrganizationCopilotRequests::of,
                GitHubWebhookAppPermissionsOrganizationCopilotRequests::value,
                "unknown-value",
                GitHubWebhookAppPermissionsOrganizationCopilotRequests.UNRECOGNIZED);
    }
}
