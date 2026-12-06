package io.github.piotr_janczukowicz.github.webhook.enterprise;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder {

    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder() {}

    public static GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder builder() {
        return new GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder();
    }

    public static GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder builder(final GitHubWebhookEnterpriseAnonymousAccessEnabledEvent from) {
        return new GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder()
                .sender(from.sender());
    }

    public GitHubWebhookEnterpriseAnonymousAccessEnabledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookEnterpriseAnonymousAccessEnabledEvent build() {
        return new GitHubWebhookEnterpriseAnonymousAccessEnabledEvent(sender);
    }
}
