package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookHookResponseBuilder {

    private Integer code;
    private String status;
    private String message;

    private GitHubWebhookHookResponseBuilder() {}

    public static GitHubWebhookHookResponseBuilder builder() {
        return new GitHubWebhookHookResponseBuilder();
    }

    public static GitHubWebhookHookResponseBuilder builder(final GitHubWebhookHookResponse from) {
        return new GitHubWebhookHookResponseBuilder()
                .code(from.code())
                .status(from.status())
                .message(from.message());
    }

    public GitHubWebhookHookResponseBuilder code(final Integer code) {
        this.code = code;
        return this;
    }

    public GitHubWebhookHookResponseBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookHookResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubWebhookHookResponse build() {
        return new GitHubWebhookHookResponse(code, status, message);
    }
}
