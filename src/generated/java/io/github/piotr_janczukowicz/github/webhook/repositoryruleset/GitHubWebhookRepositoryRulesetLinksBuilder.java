package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRulesetLinksBuilder {

    private GitHubWebhookRepositoryRulesetLinksHtml self;
    private GitHubWebhookRepositoryRulesetLinksHtml html;

    private GitHubWebhookRepositoryRulesetLinksBuilder() {}

    public static GitHubWebhookRepositoryRulesetLinksBuilder builder() {
        return new GitHubWebhookRepositoryRulesetLinksBuilder();
    }

    public static GitHubWebhookRepositoryRulesetLinksBuilder builder(final GitHubWebhookRepositoryRulesetLinks from) {
        return new GitHubWebhookRepositoryRulesetLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public GitHubWebhookRepositoryRulesetLinksBuilder self(final GitHubWebhookRepositoryRulesetLinksHtml self) {
        this.self = self;
        return this;
    }

    public GitHubWebhookRepositoryRulesetLinksBuilder html(final GitHubWebhookRepositoryRulesetLinksHtml html) {
        this.html = html;
        return this;
    }

    public GitHubWebhookRepositoryRulesetLinks build() {
        return new GitHubWebhookRepositoryRulesetLinks(self, html);
    }
}
