package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitHubWebhookBaseGistBuilder {

    private String url;
    private String forksUrl;
    private String commitsUrl;
    private String id;
    private String nodeId;
    private String gitPullUrl;
    private String gitPushUrl;
    private String htmlUrl;
    private Map<String, GitHubWebhookBaseGistFiles> files;
    private boolean isPublic;
    private Instant createdAt;
    private Instant updatedAt;
    private String description;
    private int comments;
    private Boolean commentsEnabled;
    private String commentsUrl;
    private GitHubWebhookSimpleUser owner;
    private Boolean truncated;

    private GitHubWebhookBaseGistBuilder() {}

    public static GitHubWebhookBaseGistBuilder builder() {
        return new GitHubWebhookBaseGistBuilder();
    }

    public static GitHubWebhookBaseGistBuilder builder(final GitHubWebhookBaseGist from) {
        return new GitHubWebhookBaseGistBuilder()
                .url(from.url())
                .forksUrl(from.forksUrl())
                .commitsUrl(from.commitsUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .gitPullUrl(from.gitPullUrl())
                .gitPushUrl(from.gitPushUrl())
                .htmlUrl(from.htmlUrl())
                .files(from.files())
                .isPublic(from.isPublic())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .description(from.description())
                .comments(from.comments())
                .commentsEnabled(from.commentsEnabled())
                .commentsUrl(from.commentsUrl())
                .owner(from.owner())
                .truncated(from.truncated());
    }

    public GitHubWebhookBaseGistBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookBaseGistBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookBaseGistBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookBaseGistBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookBaseGistBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookBaseGistBuilder gitPullUrl(final String gitPullUrl) {
        this.gitPullUrl = gitPullUrl;
        return this;
    }

    public GitHubWebhookBaseGistBuilder gitPushUrl(final String gitPushUrl) {
        this.gitPushUrl = gitPushUrl;
        return this;
    }

    public GitHubWebhookBaseGistBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookBaseGistBuilder files(final Map<String, GitHubWebhookBaseGistFiles> files) {
        this.files = files;
        return this;
    }

    public GitHubWebhookBaseGistBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubWebhookBaseGistBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookBaseGistBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookBaseGistBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookBaseGistBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookBaseGistBuilder commentsEnabled(final Boolean commentsEnabled) {
        this.commentsEnabled = commentsEnabled;
        return this;
    }

    public GitHubWebhookBaseGistBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookBaseGistBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookBaseGistBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitHubWebhookBaseGist build() {
        return new GitHubWebhookBaseGist(url, forksUrl, commitsUrl, id, nodeId, gitPullUrl, gitPushUrl, htmlUrl, files, isPublic, createdAt, updatedAt, description, comments, commentsEnabled, commentsUrl, owner, truncated);
    }
}
