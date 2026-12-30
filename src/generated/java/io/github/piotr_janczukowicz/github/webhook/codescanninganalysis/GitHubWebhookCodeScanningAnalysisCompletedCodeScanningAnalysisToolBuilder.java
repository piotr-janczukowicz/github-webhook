package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder {

    private String name;

    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder() {}

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder builder() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder();
    }

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder builder(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool from) {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder()
                .name(from.name());
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisToolBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool build() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisTool(name);
    }
}
