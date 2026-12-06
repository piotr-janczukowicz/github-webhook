package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder {

    private Long id;
    private String login;

    private GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder() {}

    public static GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder builder() {
        return new GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder();
    }

    public static GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder builder(final GitHubWebhookDependabotAlertDismissalRequestRequester from) {
        return new GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder()
                .id(from.id())
                .login(from.login());
    }

    public GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestRequesterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestRequester build() {
        return new GitHubWebhookDependabotAlertDismissalRequestRequester(id, login);
    }
}
