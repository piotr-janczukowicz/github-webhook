package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookFileExtensionRestrictionParametersBuilder {

    private List<String> restrictedFileExtensions;

    private GitHubWebhookFileExtensionRestrictionParametersBuilder() {}

    public static GitHubWebhookFileExtensionRestrictionParametersBuilder builder() {
        return new GitHubWebhookFileExtensionRestrictionParametersBuilder();
    }

    public static GitHubWebhookFileExtensionRestrictionParametersBuilder builder(final GitHubWebhookFileExtensionRestrictionParameters from) {
        return new GitHubWebhookFileExtensionRestrictionParametersBuilder()
                .restrictedFileExtensions(from.restrictedFileExtensions());
    }

    public GitHubWebhookFileExtensionRestrictionParametersBuilder restrictedFileExtensions(final List<String> restrictedFileExtensions) {
        this.restrictedFileExtensions = restrictedFileExtensions;
        return this;
    }

    public GitHubWebhookFileExtensionRestrictionParameters build() {
        return new GitHubWebhookFileExtensionRestrictionParameters(restrictedFileExtensions);
    }
}
