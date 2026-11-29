package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookFilePathRestrictionTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookFilePathRestrictionType> {

    GitHubWebhookFilePathRestrictionTypeTest() {
        super(
                GitHubWebhookFilePathRestrictionType.class,
                GitHubWebhookFilePathRestrictionType::of,
                GitHubWebhookFilePathRestrictionType::value,
                "unknown-value",
                GitHubWebhookFilePathRestrictionType.UNRECOGNIZED);
    }
}
