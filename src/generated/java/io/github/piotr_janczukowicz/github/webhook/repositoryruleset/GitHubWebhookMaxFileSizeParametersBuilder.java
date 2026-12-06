package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookMaxFileSizeParametersBuilder {

    private List<String> ignoredFilePaths;
    private long maxFileSize;

    private GitHubWebhookMaxFileSizeParametersBuilder() {}

    public static GitHubWebhookMaxFileSizeParametersBuilder builder() {
        return new GitHubWebhookMaxFileSizeParametersBuilder();
    }

    public static GitHubWebhookMaxFileSizeParametersBuilder builder(final GitHubWebhookMaxFileSizeParameters from) {
        return new GitHubWebhookMaxFileSizeParametersBuilder()
                .ignoredFilePaths(from.ignoredFilePaths())
                .maxFileSize(from.maxFileSize());
    }

    public GitHubWebhookMaxFileSizeParametersBuilder ignoredFilePaths(final List<String> ignoredFilePaths) {
        this.ignoredFilePaths = ignoredFilePaths;
        return this;
    }

    public GitHubWebhookMaxFileSizeParametersBuilder maxFileSize(final long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitHubWebhookMaxFileSizeParameters build() {
        return new GitHubWebhookMaxFileSizeParameters(ignoredFilePaths, maxFileSize);
    }
}
