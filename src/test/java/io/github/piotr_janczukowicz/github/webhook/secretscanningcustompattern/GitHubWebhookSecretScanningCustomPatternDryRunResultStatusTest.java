package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningCustomPatternDryRunResultStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningCustomPatternDryRunResultStatus> {

    GitHubWebhookSecretScanningCustomPatternDryRunResultStatusTest() {
        super(
                GitHubWebhookSecretScanningCustomPatternDryRunResultStatus.class,
                GitHubWebhookSecretScanningCustomPatternDryRunResultStatus::of,
                GitHubWebhookSecretScanningCustomPatternDryRunResultStatus::value,
                "unknown-value",
                GitHubWebhookSecretScanningCustomPatternDryRunResultStatus.UNRECOGNIZED);
    }
}
