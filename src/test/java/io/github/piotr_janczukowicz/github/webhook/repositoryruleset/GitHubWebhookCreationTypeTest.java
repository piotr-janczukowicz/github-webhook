package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCreationTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookCreationType> {

    GitHubWebhookCreationTypeTest() {
        super(
                GitHubWebhookCreationType.class,
                GitHubWebhookCreationType::of,
                GitHubWebhookCreationType::value,
                "unknown-value",
                GitHubWebhookCreationType.UNRECOGNIZED);
    }
}
