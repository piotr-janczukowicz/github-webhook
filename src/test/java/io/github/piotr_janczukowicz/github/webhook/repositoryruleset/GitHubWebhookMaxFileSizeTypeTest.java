package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMaxFileSizeTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookMaxFileSizeType> {

    GitHubWebhookMaxFileSizeTypeTest() {
        super(
                GitHubWebhookMaxFileSizeType.class,
                GitHubWebhookMaxFileSizeType::of,
                GitHubWebhookMaxFileSizeType::value,
                "unknown-value",
                GitHubWebhookMaxFileSizeType.UNRECOGNIZED);
    }
}
