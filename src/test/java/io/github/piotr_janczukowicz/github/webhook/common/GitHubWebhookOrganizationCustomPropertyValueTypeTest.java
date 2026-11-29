package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookOrganizationCustomPropertyValueTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookOrganizationCustomPropertyValueType> {

    GitHubWebhookOrganizationCustomPropertyValueTypeTest() {
        super(
                GitHubWebhookOrganizationCustomPropertyValueType.class,
                GitHubWebhookOrganizationCustomPropertyValueType::of,
                GitHubWebhookOrganizationCustomPropertyValueType::value,
                "unknown-value",
                GitHubWebhookOrganizationCustomPropertyValueType.UNRECOGNIZED);
    }
}
