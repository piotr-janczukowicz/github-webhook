package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookFileExtensionRestrictionTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookFileExtensionRestrictionType> {

    GitHubWebhookFileExtensionRestrictionTypeTest() {
        super(
                GitHubWebhookFileExtensionRestrictionType.class,
                GitHubWebhookFileExtensionRestrictionType::of,
                GitHubWebhookFileExtensionRestrictionType::value,
                "unknown-value",
                GitHubWebhookFileExtensionRestrictionType.UNRECOGNIZED);
    }
}
