package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPageBuildValueBuilder {

    private String commit;
    private Instant createdAt;
    private int duration;
    private GitHubWebhookPageBuildValueError error;
    private GitHubWebhookUser pusher;
    private String status;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookPageBuildValueBuilder() {}

    public static GitHubWebhookPageBuildValueBuilder builder() {
        return new GitHubWebhookPageBuildValueBuilder();
    }

    public static GitHubWebhookPageBuildValueBuilder builder(final GitHubWebhookPageBuildValue from) {
        return new GitHubWebhookPageBuildValueBuilder()
                .commit(from.commit())
                .createdAt(from.createdAt())
                .duration(from.duration())
                .error(from.error())
                .pusher(from.pusher())
                .status(from.status())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookPageBuildValueBuilder commit(final String commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder duration(final int duration) {
        this.duration = duration;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder error(final GitHubWebhookPageBuildValueError error) {
        this.error = error;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder pusher(final GitHubWebhookUser pusher) {
        this.pusher = pusher;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPageBuildValueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPageBuildValue build() {
        return new GitHubWebhookPageBuildValue(commit, createdAt, duration, error, pusher, status, updatedAt, url);
    }
}
