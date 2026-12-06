package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookDismissalRestrictionBuilder {

    private List<GitHubWebhookActor> allowedActors;
    private boolean enabled;

    private GitHubWebhookDismissalRestrictionBuilder() {}

    public static GitHubWebhookDismissalRestrictionBuilder builder() {
        return new GitHubWebhookDismissalRestrictionBuilder();
    }

    public static GitHubWebhookDismissalRestrictionBuilder builder(final GitHubWebhookDismissalRestriction from) {
        return new GitHubWebhookDismissalRestrictionBuilder()
                .allowedActors(from.allowedActors())
                .enabled(from.enabled());
    }

    public GitHubWebhookDismissalRestrictionBuilder allowedActors(final List<GitHubWebhookActor> allowedActors) {
        this.allowedActors = allowedActors;
        return this;
    }

    public GitHubWebhookDismissalRestrictionBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubWebhookDismissalRestriction build() {
        return new GitHubWebhookDismissalRestriction(allowedActors, enabled);
    }
}
