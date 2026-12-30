package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder {

    private long id;
    private int runAttempt;
    private Long workflowId;

    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder() {}

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder builder() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder();
    }

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder builder(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun from) {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder()
                .id(from.id())
                .runAttempt(from.runAttempt())
                .workflowId(from.workflowId());
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder runAttempt(final int runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRunBuilder workflowId(final Long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun build() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisWorkflowRun(id, runAttempt, workflowId);
    }
}
