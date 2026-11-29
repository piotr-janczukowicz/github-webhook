package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookMaxFilePathLengthTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookMaxFilePathLengthType> {

    GitHubWebhookMaxFilePathLengthTypeTest() {
        super(
                GitHubWebhookMaxFilePathLengthType.class,
                GitHubWebhookMaxFilePathLengthType::of,
                GitHubWebhookMaxFilePathLengthType::value,
                "unknown-value",
                GitHubWebhookMaxFilePathLengthType.UNRECOGNIZED);
    }
}
