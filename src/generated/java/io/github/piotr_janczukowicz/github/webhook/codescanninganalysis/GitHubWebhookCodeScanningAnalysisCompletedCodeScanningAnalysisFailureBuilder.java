package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder {

    private List<String> errors;

    private GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder() {}

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder builder() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder();
    }

    public static GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder builder(final GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure from) {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder()
                .errors(from.errors());
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailureBuilder errors(final List<String> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure build() {
        return new GitHubWebhookCodeScanningAnalysisCompletedCodeScanningAnalysisFailure(errors);
    }
}
