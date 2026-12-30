package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.github.webhook.common.CommonCatalogFixtures;
import java.util.List;

final class CodeScanningAnalysisCatalogFixtures {

    private CodeScanningAnalysisCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis
            webhookCodeScanningAnalysisCompletedCodeScanningAnalysis() {
        return GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder.builder()
                .conclusion(GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion.FAILURE)
                .sarifId("4f8c4b72-21de-4d98-a425-2d825750d4fa")
                .ref("refs/heads/main")
                .commitSha("7f3a2e3fd5e1736ddf6f0da15db67c49c35a4921")
                .tools(List.of(webhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool()))
                .workflowRun(webhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun())
                .analysesUrl(
                        "https://api.github.com/repos/octo-org/octo-repo/code-scanning/analyses?sarif_id=4f8c4b72-21de-4d98-a425-2d825750d4fa")
                .failure(webhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure())
                .build();
    }

    static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure
            webhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure() {
        return GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder.builder()
                .errors(List.of("error"))
                .build();
    }

    static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool
            webhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool() {
        return GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder.builder()
                .name("CodeQL")
                .build();
    }

    static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun
            webhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun() {
        return GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder.builder()
                .id(3_000_000_000L)
                .runAttempt(1)
                .workflowId(3_000_000_000L)
                .build();
    }

    static GitHubWebhookCodeScanningAnalysisCompletedEvent webhookCodeScanningAnalysisCompletedEvent() {
        return GitHubWebhookCodeScanningAnalysisCompletedEventBuilder.builder()
                .codeScanningAnalysis(webhookCodeScanningAnalysisCompletedCodeScanningAnalysis())
                .repository(CommonCatalogFixtures.webhookForkRepository())
                .enterprise(CommonCatalogFixtures.webhookEnterprise())
                .installation(CommonCatalogFixtures.webhookSimpleInstallation())
                .organization(CommonCatalogFixtures.webhookOrganizationSimple())
                .sender(CommonCatalogFixtures.webhookSimpleUser())
                .build();
    }
}
