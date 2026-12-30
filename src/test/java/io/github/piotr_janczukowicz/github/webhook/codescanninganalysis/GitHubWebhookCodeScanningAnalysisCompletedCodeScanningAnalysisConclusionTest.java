package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusionTest
        extends AbstractOpenStringEnumTest<GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion> {

    GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusionTest() {
        super(
                GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion.class,
                GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion::of,
                GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion::value,
                "unknown-value",
                GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion.UNRECOGNIZED);
    }
}
