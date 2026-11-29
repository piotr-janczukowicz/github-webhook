package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeQualityTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookCodeQualityType> {

    GitHubWebhookCodeQualityTypeTest() {
        super(
                GitHubWebhookCodeQualityType.class,
                GitHubWebhookCodeQualityType::of,
                GitHubWebhookCodeQualityType::value,
                "unknown-value",
                GitHubWebhookCodeQualityType.UNRECOGNIZED);
    }
}
