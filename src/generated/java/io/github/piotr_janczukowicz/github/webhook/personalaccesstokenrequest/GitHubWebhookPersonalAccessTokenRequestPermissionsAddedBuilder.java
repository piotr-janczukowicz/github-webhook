package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder {

    private Map<String, String> organization;
    private Map<String, String> repository;
    private Map<String, String> other;

    private GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder() {}

    public static GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder builder() {
        return new GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder();
    }

    public static GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder builder(final GitHubWebhookPersonalAccessTokenRequestPermissionsAdded from) {
        return new GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder()
                .organization(from.organization())
                .repository(from.repository())
                .other(from.other());
    }

    public GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder organization(final Map<String, String> organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder repository(final Map<String, String> repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestPermissionsAddedBuilder other(final Map<String, String> other) {
        this.other = other;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestPermissionsAdded build() {
        return new GitHubWebhookPersonalAccessTokenRequestPermissionsAdded(organization, repository, other);
    }
}
