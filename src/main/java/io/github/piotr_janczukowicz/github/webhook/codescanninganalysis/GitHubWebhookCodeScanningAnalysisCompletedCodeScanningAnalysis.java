package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public record GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis(
        GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion conclusion,
        String sarifId,
        String ref,
        String commitSha,
        @Nullable List<GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool> tools,
        @Nullable GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun workflowRun,
        @Nullable String analysesUrl,
        @Nullable GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure failure) {
    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis {
        requireNonNull(conclusion, "conclusion");
        requireNonNull(sarifId, "sarifId");
        requireNonNull(ref, "ref");
        requireNonNull(commitSha, "commitSha");
    }
}
