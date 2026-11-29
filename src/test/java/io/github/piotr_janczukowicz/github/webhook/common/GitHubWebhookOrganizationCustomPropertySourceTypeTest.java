package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookOrganizationCustomPropertySourceTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookOrganizationCustomPropertySourceType> {

    GitHubWebhookOrganizationCustomPropertySourceTypeTest() {
        super(
                GitHubWebhookOrganizationCustomPropertySourceType.class,
                GitHubWebhookOrganizationCustomPropertySourceType::of,
                GitHubWebhookOrganizationCustomPropertySourceType::value,
                "unknown-value",
                GitHubWebhookOrganizationCustomPropertySourceType.UNRECOGNIZED);
    }
}
