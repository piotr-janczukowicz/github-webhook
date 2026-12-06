package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookFileExtensionRestrictionBuilder {

    private GitHubWebhookFileExtensionRestrictionType type;
    private GitHubWebhookFileExtensionRestrictionParameters parameters;

    private GitHubWebhookFileExtensionRestrictionBuilder() {}

    public static GitHubWebhookFileExtensionRestrictionBuilder builder() {
        return new GitHubWebhookFileExtensionRestrictionBuilder();
    }

    public static GitHubWebhookFileExtensionRestrictionBuilder builder(final GitHubWebhookFileExtensionRestriction from) {
        return new GitHubWebhookFileExtensionRestrictionBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubWebhookFileExtensionRestrictionBuilder type(final GitHubWebhookFileExtensionRestrictionType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookFileExtensionRestrictionBuilder parameters(final GitHubWebhookFileExtensionRestrictionParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubWebhookFileExtensionRestriction build() {
        return new GitHubWebhookFileExtensionRestriction(type, parameters);
    }
}
