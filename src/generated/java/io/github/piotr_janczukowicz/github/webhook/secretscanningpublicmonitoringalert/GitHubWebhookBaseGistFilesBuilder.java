package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookBaseGistFilesBuilder {

    private String filename;
    private String type;
    private String language;
    private String rawUrl;
    private Long size;
    private String encoding;

    private GitHubWebhookBaseGistFilesBuilder() {}

    public static GitHubWebhookBaseGistFilesBuilder builder() {
        return new GitHubWebhookBaseGistFilesBuilder();
    }

    public static GitHubWebhookBaseGistFilesBuilder builder(final GitHubWebhookBaseGistFiles from) {
        return new GitHubWebhookBaseGistFilesBuilder()
                .filename(from.filename())
                .type(from.type())
                .language(from.language())
                .rawUrl(from.rawUrl())
                .size(from.size())
                .encoding(from.encoding());
    }

    public GitHubWebhookBaseGistFilesBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitHubWebhookBaseGistFilesBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookBaseGistFilesBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookBaseGistFilesBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitHubWebhookBaseGistFilesBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookBaseGistFilesBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubWebhookBaseGistFiles build() {
        return new GitHubWebhookBaseGistFiles(filename, type, language, rawUrl, size, encoding);
    }
}
