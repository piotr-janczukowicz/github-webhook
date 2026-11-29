package io.github.piotr_janczukowicz.github.webhook.customproperty;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookOrganizationCustomPropertyValuesEditableByTest
        extends AbstractOpenStringEnumTest<GitHubWebhookOrganizationCustomPropertyValuesEditableBy> {

    GitHubWebhookOrganizationCustomPropertyValuesEditableByTest() {
        super(
                GitHubWebhookOrganizationCustomPropertyValuesEditableBy.class,
                GitHubWebhookOrganizationCustomPropertyValuesEditableBy::of,
                GitHubWebhookOrganizationCustomPropertyValuesEditableBy::value,
                "unknown-value",
                GitHubWebhookOrganizationCustomPropertyValuesEditableBy.UNRECOGNIZED);
    }
}
