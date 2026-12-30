package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder {

    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion conclusion;
    private String sarifId;
    private String ref;
    private String commitSha;
    private List<GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool> tools;
    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun workflowRun;
    private String analysesUrl;
    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure failure;

    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder() {}

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder builder() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder();
    }

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder builder(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis from) {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder()
                .conclusion(from.conclusion())
                .sarifId(from.sarifId())
                .ref(from.ref())
                .commitSha(from.commitSha())
                .tools(from.tools())
                .workflowRun(from.workflowRun())
                .analysesUrl(from.analysesUrl())
                .failure(from.failure());
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder conclusion(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder sarifId(final String sarifId) {
        this.sarifId = sarifId;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder tools(final List<GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder workflowRun(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder analysesUrl(final String analysesUrl) {
        this.analysesUrl = analysesUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisBuilder failure(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure failure) {
        this.failure = failure;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis build() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysis(conclusion, sarifId, ref, commitSha, tools, workflowRun, analysesUrl, failure);
    }
}
