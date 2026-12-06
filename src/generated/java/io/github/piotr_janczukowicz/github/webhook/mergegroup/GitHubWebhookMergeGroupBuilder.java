package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMergeGroupBuilder {

    private String headSha;
    private String headRef;
    private String baseSha;
    private String baseRef;
    private GitHubWebhookSimpleCommit headCommit;

    private GitHubWebhookMergeGroupBuilder() {}

    public static GitHubWebhookMergeGroupBuilder builder() {
        return new GitHubWebhookMergeGroupBuilder();
    }

    public static GitHubWebhookMergeGroupBuilder builder(final GitHubWebhookMergeGroup from) {
        return new GitHubWebhookMergeGroupBuilder()
                .headSha(from.headSha())
                .headRef(from.headRef())
                .baseSha(from.baseSha())
                .baseRef(from.baseRef())
                .headCommit(from.headCommit());
    }

    public GitHubWebhookMergeGroupBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubWebhookMergeGroupBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubWebhookMergeGroupBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitHubWebhookMergeGroupBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubWebhookMergeGroupBuilder headCommit(final GitHubWebhookSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubWebhookMergeGroup build() {
        return new GitHubWebhookMergeGroup(headSha, headRef, baseSha, baseRef, headCommit);
    }
}
