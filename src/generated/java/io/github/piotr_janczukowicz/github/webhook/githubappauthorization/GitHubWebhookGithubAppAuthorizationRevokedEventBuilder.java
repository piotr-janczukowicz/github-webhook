package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookGithubAppAuthorizationRevokedEventBuilder {

    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookGithubAppAuthorizationRevokedEventBuilder() {}

    public static GitHubWebhookGithubAppAuthorizationRevokedEventBuilder builder() {
        return new GitHubWebhookGithubAppAuthorizationRevokedEventBuilder();
    }

    public static GitHubWebhookGithubAppAuthorizationRevokedEventBuilder builder(final GitHubWebhookGithubAppAuthorizationRevokedEvent from) {
        return new GitHubWebhookGithubAppAuthorizationRevokedEventBuilder()
                .sender(from.sender());
    }

    public GitHubWebhookGithubAppAuthorizationRevokedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookGithubAppAuthorizationRevokedEvent build() {
        return new GitHubWebhookGithubAppAuthorizationRevokedEvent(sender);
    }
}
