package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRubyGemsMetadataVersionInfoBuilder {

    private String version;

    private GitHubWebhookRubyGemsMetadataVersionInfoBuilder() {}

    public static GitHubWebhookRubyGemsMetadataVersionInfoBuilder builder() {
        return new GitHubWebhookRubyGemsMetadataVersionInfoBuilder();
    }

    public static GitHubWebhookRubyGemsMetadataVersionInfoBuilder builder(final GitHubWebhookRubyGemsMetadataVersionInfo from) {
        return new GitHubWebhookRubyGemsMetadataVersionInfoBuilder()
                .version(from.version());
    }

    public GitHubWebhookRubyGemsMetadataVersionInfoBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubWebhookRubyGemsMetadataVersionInfo build() {
        return new GitHubWebhookRubyGemsMetadataVersionInfo(version);
    }
}
