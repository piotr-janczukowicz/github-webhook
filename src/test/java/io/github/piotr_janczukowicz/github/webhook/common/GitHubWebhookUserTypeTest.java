package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookUserTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookUserType> {

    GitHubWebhookUserTypeTest() {
        super(
                GitHubWebhookUserType.class,
                GitHubWebhookUserType::of,
                GitHubWebhookUserType::value,
                "unknown-value",
                GitHubWebhookUserType.UNRECOGNIZED);
    }
}
