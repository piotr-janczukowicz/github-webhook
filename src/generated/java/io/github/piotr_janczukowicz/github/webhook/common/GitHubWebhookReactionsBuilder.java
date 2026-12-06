package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookReactionsBuilder {

    private int plusOne;
    private int minusOne;
    private int confused;
    private int eyes;
    private int heart;
    private int hooray;
    private int laugh;
    private int rocket;
    private int totalCount;
    private String url;

    private GitHubWebhookReactionsBuilder() {}

    public static GitHubWebhookReactionsBuilder builder() {
        return new GitHubWebhookReactionsBuilder();
    }

    public static GitHubWebhookReactionsBuilder builder(final GitHubWebhookReactions from) {
        return new GitHubWebhookReactionsBuilder()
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

    public GitHubWebhookReactionsBuilder plusOne(final int plusOne) {
        this.plusOne = plusOne;
        return this;
    }

    public GitHubWebhookReactionsBuilder minusOne(final int minusOne) {
        this.minusOne = minusOne;
        return this;
    }

    public GitHubWebhookReactionsBuilder confused(final int confused) {
        this.confused = confused;
        return this;
    }

    public GitHubWebhookReactionsBuilder eyes(final int eyes) {
        this.eyes = eyes;
        return this;
    }

    public GitHubWebhookReactionsBuilder heart(final int heart) {
        this.heart = heart;
        return this;
    }

    public GitHubWebhookReactionsBuilder hooray(final int hooray) {
        this.hooray = hooray;
        return this;
    }

    public GitHubWebhookReactionsBuilder laugh(final int laugh) {
        this.laugh = laugh;
        return this;
    }

    public GitHubWebhookReactionsBuilder rocket(final int rocket) {
        this.rocket = rocket;
        return this;
    }

    public GitHubWebhookReactionsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubWebhookReactionsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookReactions build() {
        return new GitHubWebhookReactions(plusOne, minusOne, confused, eyes, heart, hooray, laugh, rocket, totalCount, url);
    }
}
