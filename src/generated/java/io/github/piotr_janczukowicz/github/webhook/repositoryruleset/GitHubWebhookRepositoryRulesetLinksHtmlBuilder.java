package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepositoryRulesetLinksHtmlBuilder {

    private String href;

    private GitHubWebhookRepositoryRulesetLinksHtmlBuilder() {}

    public static GitHubWebhookRepositoryRulesetLinksHtmlBuilder builder() {
        return new GitHubWebhookRepositoryRulesetLinksHtmlBuilder();
    }

    public static GitHubWebhookRepositoryRulesetLinksHtmlBuilder builder(final GitHubWebhookRepositoryRulesetLinksHtml from) {
        return new GitHubWebhookRepositoryRulesetLinksHtmlBuilder()
                .href(from.href());
    }

    public GitHubWebhookRepositoryRulesetLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubWebhookRepositoryRulesetLinksHtml build() {
        return new GitHubWebhookRepositoryRulesetLinksHtml(href);
    }
}
