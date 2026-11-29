package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookAppPermissionsOrganizationProjectsTest
        extends AbstractOpenStringEnumTest<GitHubWebhookAppPermissionsOrganizationProjects> {

    GitHubWebhookAppPermissionsOrganizationProjectsTest() {
        super(
                GitHubWebhookAppPermissionsOrganizationProjects.class,
                GitHubWebhookAppPermissionsOrganizationProjects::of,
                GitHubWebhookAppPermissionsOrganizationProjects::value,
                "unknown-value",
                GitHubWebhookAppPermissionsOrganizationProjects.UNRECOGNIZED);
    }
}
