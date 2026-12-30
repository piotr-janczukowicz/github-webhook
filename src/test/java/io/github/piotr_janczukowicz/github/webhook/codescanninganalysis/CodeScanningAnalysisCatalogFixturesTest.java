package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeScanningAnalysisCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisIsCopied() {
        final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis fixture =
                CodeScanningAnalysisCatalogFixtures.webhookCodeScanningAnalysisCompletedCodeScanningAnalysis();

        assertThat(GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureIsCopied() {
        final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure fixture =
                CodeScanningAnalysisCatalogFixtures.webhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure();

        assertThat(GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolIsCopied() {
        final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool fixture =
                CodeScanningAnalysisCatalogFixtures.webhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool();

        assertThat(GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunIsCopied() {
        final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun fixture =
                CodeScanningAnalysisCatalogFixtures
                        .webhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun();

        assertThat(GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAnalysisCompletedEventIsCopied() {
        final GitHubWebhookCodeScanningAnalysisCompletedEvent fixture =
                CodeScanningAnalysisCatalogFixtures.webhookCodeScanningAnalysisCompletedEvent();

        assertThat(GitHubWebhookCodeScanningAnalysisCompletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
