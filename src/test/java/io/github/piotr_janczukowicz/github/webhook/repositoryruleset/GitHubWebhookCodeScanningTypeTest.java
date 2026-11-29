package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningTypeTest extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningType> {

    GitHubWebhookCodeScanningTypeTest() {
        super(
                GitHubWebhookCodeScanningType.class,
                GitHubWebhookCodeScanningType::of,
                GitHubWebhookCodeScanningType::value,
                "unknown-value",
                GitHubWebhookCodeScanningType.UNRECOGNIZED);
    }
}
