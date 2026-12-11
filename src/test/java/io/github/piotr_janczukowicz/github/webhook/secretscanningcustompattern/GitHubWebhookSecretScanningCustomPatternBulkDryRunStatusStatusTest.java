package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus> {

    GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatusTest() {
        super(
                GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus.class,
                GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus::of,
                GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus::value,
                "unknown-value",
                GitHubWebhookSecretScanningCustomPatternBulkDryRunStatusStatus.UNRECOGNIZED);
    }
}
