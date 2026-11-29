package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCustomPropertyForOrganizationValuesEditableByTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCustomPropertyForOrganizationValuesEditableBy> {

    GitHubWebhookCustomPropertyForOrganizationValuesEditableByTest() {
        super(
                GitHubWebhookCustomPropertyForOrganizationValuesEditableBy.class,
                GitHubWebhookCustomPropertyForOrganizationValuesEditableBy::of,
                GitHubWebhookCustomPropertyForOrganizationValuesEditableBy::value,
                "unknown-value",
                GitHubWebhookCustomPropertyForOrganizationValuesEditableBy.UNRECOGNIZED);
    }
}
