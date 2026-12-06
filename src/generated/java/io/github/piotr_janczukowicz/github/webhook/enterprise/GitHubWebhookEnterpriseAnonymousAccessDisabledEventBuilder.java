package io.github.piotr_janczukowicz.github.webhook.enterprise;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder {

    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder() {}

    public static GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder builder() {
        return new GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder();
    }

    public static GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder builder(final GitHubWebhookEnterpriseAnonymousAccessDisabledEvent from) {
        return new GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder()
                .sender(from.sender());
    }

    public GitHubWebhookEnterpriseAnonymousAccessDisabledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookEnterpriseAnonymousAccessDisabledEvent build() {
        return new GitHubWebhookEnterpriseAnonymousAccessDisabledEvent(sender);
    }
}
