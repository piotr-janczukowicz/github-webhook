package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder {

    private String cweId;
    private String name;

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder() {}

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder builder(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe from) {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder()
                .cweId(from.cweId())
                .name(from.name());
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder cweId(final String cweId) {
        this.cweId = cweId;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe build() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe(cweId, name);
    }
}
