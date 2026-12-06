package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookAlertInstanceLocationBuilder {

    private Integer endColumn;
    private Integer endLine;
    private String path;
    private Integer startColumn;
    private Integer startLine;

    private GitHubWebhookAlertInstanceLocationBuilder() {}

    public static GitHubWebhookAlertInstanceLocationBuilder builder() {
        return new GitHubWebhookAlertInstanceLocationBuilder();
    }

    public static GitHubWebhookAlertInstanceLocationBuilder builder(final GitHubWebhookAlertInstanceLocation from) {
        return new GitHubWebhookAlertInstanceLocationBuilder()
                .endColumn(from.endColumn())
                .endLine(from.endLine())
                .path(from.path())
                .startColumn(from.startColumn())
                .startLine(from.startLine());
    }

    public GitHubWebhookAlertInstanceLocationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubWebhookAlertInstanceLocationBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubWebhookAlertInstanceLocationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookAlertInstanceLocationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubWebhookAlertInstanceLocationBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookAlertInstanceLocation build() {
        return new GitHubWebhookAlertInstanceLocation(endColumn, endLine, path, startColumn, startLine);
    }
}
