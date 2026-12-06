package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDependabotAlertDismissalRequestBuilder {

    private Long id;
    private GitHubWebhookDependabotAlertDismissalRequestStatus status;
    private GitHubWebhookDependabotAlertDismissalRequestRequester requester;
    private Instant createdAt;
    private String url;

    private GitHubWebhookDependabotAlertDismissalRequestBuilder() {}

    public static GitHubWebhookDependabotAlertDismissalRequestBuilder builder() {
        return new GitHubWebhookDependabotAlertDismissalRequestBuilder();
    }

    public static GitHubWebhookDependabotAlertDismissalRequestBuilder builder(final GitHubWebhookDependabotAlertDismissalRequest from) {
        return new GitHubWebhookDependabotAlertDismissalRequestBuilder()
                .id(from.id())
                .status(from.status())
                .requester(from.requester())
                .createdAt(from.createdAt())
                .url(from.url());
    }

    public GitHubWebhookDependabotAlertDismissalRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestBuilder status(final GitHubWebhookDependabotAlertDismissalRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestBuilder requester(final GitHubWebhookDependabotAlertDismissalRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDependabotAlertDismissalRequest build() {
        return new GitHubWebhookDependabotAlertDismissalRequest(id, status, requester, createdAt, url);
    }
}
