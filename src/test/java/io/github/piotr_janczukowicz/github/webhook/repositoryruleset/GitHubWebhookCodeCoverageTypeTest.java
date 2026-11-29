package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeCoverageTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookCodeCoverageType> {

    GitHubWebhookCodeCoverageTypeTest() {
        super(
                GitHubWebhookCodeCoverageType.class,
                GitHubWebhookCodeCoverageType::of,
                GitHubWebhookCodeCoverageType::value,
                "unknown-value",
                GitHubWebhookCodeCoverageType.UNRECOGNIZED);
    }
}
