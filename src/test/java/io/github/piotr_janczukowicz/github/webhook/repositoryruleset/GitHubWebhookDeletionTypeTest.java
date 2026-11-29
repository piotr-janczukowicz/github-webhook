package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDeletionTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookDeletionType> {

    GitHubWebhookDeletionTypeTest() {
        super(
                GitHubWebhookDeletionType.class,
                GitHubWebhookDeletionType::of,
                GitHubWebhookDeletionType::value,
                "unknown-value",
                GitHubWebhookDeletionType.UNRECOGNIZED);
    }
}
