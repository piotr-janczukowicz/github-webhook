package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerModeTest
        extends AbstractOpenStringEnumTest<
                GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode> {

    GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerModeTest() {
        super(
                GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode.class,
                GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode::of,
                GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode::value,
                "unknown-value",
                GitHubWebhookSecurityAndAnalysisSecretScanningDelegatedBypassOptionsReviewerMode.UNRECOGNIZED);
    }
}
