package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookFilePathRestrictionParametersBuilder {

    private List<String> ignoredFilePaths;
    private List<String> restrictedFilePaths;

    private GitHubWebhookFilePathRestrictionParametersBuilder() {}

    public static GitHubWebhookFilePathRestrictionParametersBuilder builder() {
        return new GitHubWebhookFilePathRestrictionParametersBuilder();
    }

    public static GitHubWebhookFilePathRestrictionParametersBuilder builder(final GitHubWebhookFilePathRestrictionParameters from) {
        return new GitHubWebhookFilePathRestrictionParametersBuilder()
                .ignoredFilePaths(from.ignoredFilePaths())
                .restrictedFilePaths(from.restrictedFilePaths());
    }

    public GitHubWebhookFilePathRestrictionParametersBuilder ignoredFilePaths(final List<String> ignoredFilePaths) {
        this.ignoredFilePaths = ignoredFilePaths;
        return this;
    }

    public GitHubWebhookFilePathRestrictionParametersBuilder restrictedFilePaths(final List<String> restrictedFilePaths) {
        this.restrictedFilePaths = restrictedFilePaths;
        return this;
    }

    public GitHubWebhookFilePathRestrictionParameters build() {
        return new GitHubWebhookFilePathRestrictionParameters(ignoredFilePaths, restrictedFilePaths);
    }
}
