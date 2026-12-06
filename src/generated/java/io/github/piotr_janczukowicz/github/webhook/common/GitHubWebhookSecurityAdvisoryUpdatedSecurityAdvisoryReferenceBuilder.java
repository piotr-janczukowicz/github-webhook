package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder {

    private String url;

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder() {}

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder builder(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference from) {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder()
                .url(from.url());
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReferenceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference build() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference(url);
    }
}
