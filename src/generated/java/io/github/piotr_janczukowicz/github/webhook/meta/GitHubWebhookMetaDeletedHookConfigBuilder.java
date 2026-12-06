package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMetaDeletedHookConfigBuilder {

    private GitHubWebhookMetaDeletedHookConfigContentType contentType;
    private String insecureSsl;
    private String secret;
    private String url;

    private GitHubWebhookMetaDeletedHookConfigBuilder() {}

    public static GitHubWebhookMetaDeletedHookConfigBuilder builder() {
        return new GitHubWebhookMetaDeletedHookConfigBuilder();
    }

    public static GitHubWebhookMetaDeletedHookConfigBuilder builder(final GitHubWebhookMetaDeletedHookConfig from) {
        return new GitHubWebhookMetaDeletedHookConfigBuilder()
                .contentType(from.contentType())
                .insecureSsl(from.insecureSsl())
                .secret(from.secret())
                .url(from.url());
    }

    public GitHubWebhookMetaDeletedHookConfigBuilder contentType(final GitHubWebhookMetaDeletedHookConfigContentType contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookMetaDeletedHookConfigBuilder insecureSsl(final String insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubWebhookMetaDeletedHookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubWebhookMetaDeletedHookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookMetaDeletedHookConfig build() {
        return new GitHubWebhookMetaDeletedHookConfig(contentType, insecureSsl, secret, url);
    }
}
