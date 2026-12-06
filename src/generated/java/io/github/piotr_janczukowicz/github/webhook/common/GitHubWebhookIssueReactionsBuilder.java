package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueReactionsBuilder {

    private Integer plusOne;
    private Integer minusOne;
    private Integer confused;
    private Integer eyes;
    private Integer heart;
    private Integer hooray;
    private Integer laugh;
    private Integer rocket;
    private Integer totalCount;
    private String url;

    private GitHubWebhookIssueReactionsBuilder() {}

    public static GitHubWebhookIssueReactionsBuilder builder() {
        return new GitHubWebhookIssueReactionsBuilder();
    }

    public static GitHubWebhookIssueReactionsBuilder builder(final GitHubWebhookIssueReactions from) {
        return new GitHubWebhookIssueReactionsBuilder()
                .plusOne(from.plusOne())
                .minusOne(from.minusOne())
                .confused(from.confused())
                .eyes(from.eyes())
                .heart(from.heart())
                .hooray(from.hooray())
                .laugh(from.laugh())
                .rocket(from.rocket())
                .totalCount(from.totalCount())
                .url(from.url());
    }

    public GitHubWebhookIssueReactionsBuilder plusOne(final Integer plusOne) {
        this.plusOne = plusOne;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder minusOne(final Integer minusOne) {
        this.minusOne = minusOne;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder confused(final Integer confused) {
        this.confused = confused;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder eyes(final Integer eyes) {
        this.eyes = eyes;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder heart(final Integer heart) {
        this.heart = heart;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder hooray(final Integer hooray) {
        this.hooray = hooray;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder laugh(final Integer laugh) {
        this.laugh = laugh;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder rocket(final Integer rocket) {
        this.rocket = rocket;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubWebhookIssueReactionsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueReactions build() {
        return new GitHubWebhookIssueReactions(plusOne, minusOne, confused, eyes, heart, hooray, laugh, rocket, totalCount, url);
    }
}
