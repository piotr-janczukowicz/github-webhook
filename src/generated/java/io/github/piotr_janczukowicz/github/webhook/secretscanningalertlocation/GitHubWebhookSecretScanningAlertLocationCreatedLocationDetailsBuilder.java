package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder {

    private String path;
    private Integer startLine;
    private Integer endLine;
    private Integer startColumn;
    private Integer endColumn;
    private String blobSha;
    private String blobUrl;
    private String commitSha;
    private String commitUrl;
    private String htmlUrl;
    private String pageUrl;
    private String issueTitleUrl;
    private String issueBodyUrl;
    private String issueCommentUrl;
    private String discussionTitleUrl;
    private String discussionBodyUrl;
    private String discussionCommentUrl;
    private String pullRequestTitleUrl;
    private String pullRequestBodyUrl;
    private String pullRequestCommentUrl;
    private String pullRequestReviewUrl;
    private String pullRequestReviewCommentUrl;
    private Long workflowRunId;
    private Long jobId;

    private GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder() {}

    public static GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder builder() {
        return new GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder();
    }

    public static GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder builder(final GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails from) {
        return new GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .blobUrl(from.blobUrl())
                .commitSha(from.commitSha())
                .commitUrl(from.commitUrl())
                .htmlUrl(from.htmlUrl())
                .pageUrl(from.pageUrl())
                .issueTitleUrl(from.issueTitleUrl())
                .issueBodyUrl(from.issueBodyUrl())
                .issueCommentUrl(from.issueCommentUrl())
                .discussionTitleUrl(from.discussionTitleUrl())
                .discussionBodyUrl(from.discussionBodyUrl())
                .discussionCommentUrl(from.discussionCommentUrl())
                .pullRequestTitleUrl(from.pullRequestTitleUrl())
                .pullRequestBodyUrl(from.pullRequestBodyUrl())
                .pullRequestCommentUrl(from.pullRequestCommentUrl())
                .pullRequestReviewUrl(from.pullRequestReviewUrl())
                .pullRequestReviewCommentUrl(from.pullRequestReviewCommentUrl())
                .workflowRunId(from.workflowRunId())
                .jobId(from.jobId());
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder blobUrl(final String blobUrl) {
        this.blobUrl = blobUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder pageUrl(final String pageUrl) {
        this.pageUrl = pageUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder issueTitleUrl(final String issueTitleUrl) {
        this.issueTitleUrl = issueTitleUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder issueBodyUrl(final String issueBodyUrl) {
        this.issueBodyUrl = issueBodyUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder discussionTitleUrl(final String discussionTitleUrl) {
        this.discussionTitleUrl = discussionTitleUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder discussionBodyUrl(final String discussionBodyUrl) {
        this.discussionBodyUrl = discussionBodyUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder discussionCommentUrl(final String discussionCommentUrl) {
        this.discussionCommentUrl = discussionCommentUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder pullRequestTitleUrl(final String pullRequestTitleUrl) {
        this.pullRequestTitleUrl = pullRequestTitleUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder pullRequestBodyUrl(final String pullRequestBodyUrl) {
        this.pullRequestBodyUrl = pullRequestBodyUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder pullRequestCommentUrl(final String pullRequestCommentUrl) {
        this.pullRequestCommentUrl = pullRequestCommentUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder pullRequestReviewUrl(final String pullRequestReviewUrl) {
        this.pullRequestReviewUrl = pullRequestReviewUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder pullRequestReviewCommentUrl(final String pullRequestReviewCommentUrl) {
        this.pullRequestReviewCommentUrl = pullRequestReviewCommentUrl;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder workflowRunId(final Long workflowRunId) {
        this.workflowRunId = workflowRunId;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetailsBuilder jobId(final Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails build() {
        return new GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails(path, startLine, endLine, startColumn, endColumn, blobSha, blobUrl, commitSha, commitUrl, htmlUrl, pageUrl, issueTitleUrl, issueBodyUrl, issueCommentUrl, discussionTitleUrl, discussionBodyUrl, discussionCommentUrl, pullRequestTitleUrl, pullRequestBodyUrl, pullRequestCommentUrl, pullRequestReviewUrl, pullRequestReviewCommentUrl, workflowRunId, jobId);
    }
}
