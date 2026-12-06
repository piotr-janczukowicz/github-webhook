package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCheckRunOutputBuilder {

    private int annotationsCount;
    private String annotationsUrl;
    private String summary;
    private String text;
    private String title;

    private GitHubWebhookCheckRunOutputBuilder() {}

    public static GitHubWebhookCheckRunOutputBuilder builder() {
        return new GitHubWebhookCheckRunOutputBuilder();
    }

    public static GitHubWebhookCheckRunOutputBuilder builder(final GitHubWebhookCheckRunOutput from) {
        return new GitHubWebhookCheckRunOutputBuilder()
                .annotationsCount(from.annotationsCount())
                .annotationsUrl(from.annotationsUrl())
                .summary(from.summary())
                .text(from.text())
                .title(from.title());
    }

    public GitHubWebhookCheckRunOutputBuilder annotationsCount(final int annotationsCount) {
        this.annotationsCount = annotationsCount;
        return this;
    }

    public GitHubWebhookCheckRunOutputBuilder annotationsUrl(final String annotationsUrl) {
        this.annotationsUrl = annotationsUrl;
        return this;
    }

    public GitHubWebhookCheckRunOutputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookCheckRunOutputBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubWebhookCheckRunOutputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookCheckRunOutput build() {
        return new GitHubWebhookCheckRunOutput(annotationsCount, annotationsUrl, summary, text, title);
    }
}
