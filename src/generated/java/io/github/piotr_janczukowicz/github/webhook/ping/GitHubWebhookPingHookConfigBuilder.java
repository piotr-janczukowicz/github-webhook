package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPingHookConfigBuilder {

    private GitHubWebhookPingHookConfigContentType contentType;
    private GitHubWebhookPingHookConfigInsecureSsl insecureSsl;
    private String secret;
    private String url;

    private GitHubWebhookPingHookConfigBuilder() {}

    public static GitHubWebhookPingHookConfigBuilder builder() {
        return new GitHubWebhookPingHookConfigBuilder();
    }

    public static GitHubWebhookPingHookConfigBuilder builder(final GitHubWebhookPingHookConfig from) {
        return new GitHubWebhookPingHookConfigBuilder()
                .contentType(from.contentType())
                .insecureSsl(from.insecureSsl())
                .secret(from.secret())
                .url(from.url());
    }

    public GitHubWebhookPingHookConfigBuilder contentType(final GitHubWebhookPingHookConfigContentType contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookPingHookConfigBuilder insecureSsl(final GitHubWebhookPingHookConfigInsecureSsl insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubWebhookPingHookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubWebhookPingHookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPingHookConfig build() {
        return new GitHubWebhookPingHookConfig(contentType, insecureSsl, secret, url);
    }
}
