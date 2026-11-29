package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookNonFastForwardTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookNonFastForwardType> {

    GitHubWebhookNonFastForwardTypeTest() {
        super(
                GitHubWebhookNonFastForwardType.class,
                GitHubWebhookNonFastForwardType::of,
                GitHubWebhookNonFastForwardType::value,
                "unknown-value",
                GitHubWebhookNonFastForwardType.UNRECOGNIZED);
    }
}
