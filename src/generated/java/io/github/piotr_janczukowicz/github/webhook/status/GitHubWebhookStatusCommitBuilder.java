package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookStatusCommitBuilder {

    private GitHubWebhookUser author;
    private String commentsUrl;
    private GitHubWebhookStatusCommitValue commit;
    private GitHubWebhookUser committer;
    private String htmlUrl;
    private String nodeId;
    private List<GitHubWebhookStatusCommitParent> parents;
    private String sha;
    private String url;

    private GitHubWebhookStatusCommitBuilder() {}

    public static GitHubWebhookStatusCommitBuilder builder() {
        return new GitHubWebhookStatusCommitBuilder();
    }

    public static GitHubWebhookStatusCommitBuilder builder(final GitHubWebhookStatusCommit from) {
        return new GitHubWebhookStatusCommitBuilder()
                .author(from.author())
                .commentsUrl(from.commentsUrl())
                .commit(from.commit())
                .committer(from.committer())
                .htmlUrl(from.htmlUrl())
                .nodeId(from.nodeId())
                .parents(from.parents())
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubWebhookStatusCommitBuilder author(final GitHubWebhookUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder commit(final GitHubWebhookStatusCommitValue commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder committer(final GitHubWebhookUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder parents(final List<GitHubWebhookStatusCommitParent> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookStatusCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookStatusCommit build() {
        return new GitHubWebhookStatusCommit(author, commentsUrl, commit, committer, htmlUrl, nodeId, parents, sha, url);
    }
}
