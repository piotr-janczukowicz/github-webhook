package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookAlertInstanceMessageBuilder {

    private String text;

    private GitHubWebhookAlertInstanceMessageBuilder() {}

    public static GitHubWebhookAlertInstanceMessageBuilder builder() {
        return new GitHubWebhookAlertInstanceMessageBuilder();
    }

    public static GitHubWebhookAlertInstanceMessageBuilder builder(final GitHubWebhookAlertInstanceMessage from) {
        return new GitHubWebhookAlertInstanceMessageBuilder()
                .text(from.text());
    }

    public GitHubWebhookAlertInstanceMessageBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubWebhookAlertInstanceMessage build() {
        return new GitHubWebhookAlertInstanceMessage(text);
    }
}
