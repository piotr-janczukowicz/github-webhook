package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder {

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor secretAuthor;
    private String committerEmail;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionCommit commit;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommit wikiCommit;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitle issueTitle;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBody issueBody;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueComment issueComment;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestTitle pullRequestTitle;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestBody pullRequestBody;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestComment pullRequestComment;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReviewComment pullRequestReviewComment;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReview pullRequestReview;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog pullRequestTimelineComment;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionTitle discussionTitle;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionBody discussionBody;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionComment discussionComment;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog commitMetadata;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog commitComment;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog actionsLog;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog gistBlob;
    private GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod method;

    private GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhookAttribution from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder()
                .secretAuthor(from.secretAuthor())
                .committerEmail(from.committerEmail())
                .commit(from.commit())
                .wikiCommit(from.wikiCommit())
                .issueTitle(from.issueTitle())
                .issueBody(from.issueBody())
                .issueComment(from.issueComment())
                .pullRequestTitle(from.pullRequestTitle())
                .pullRequestBody(from.pullRequestBody())
                .pullRequestComment(from.pullRequestComment())
                .pullRequestReviewComment(from.pullRequestReviewComment())
                .pullRequestReview(from.pullRequestReview())
                .pullRequestTimelineComment(from.pullRequestTimelineComment())
                .discussionTitle(from.discussionTitle())
                .discussionBody(from.discussionBody())
                .discussionComment(from.discussionComment())
                .commitMetadata(from.commitMetadata())
                .commitComment(from.commitComment())
                .actionsLog(from.actionsLog())
                .gistBlob(from.gistBlob())
                .method(from.method());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder secretAuthor(final GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor secretAuthor) {
        this.secretAuthor = secretAuthor;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder commit(final GitHubWebhookPublicMonitoringAlertWebhookAttributionCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder wikiCommit(final GitHubWebhookPublicMonitoringAlertWebhookAttributionWikiCommit wikiCommit) {
        this.wikiCommit = wikiCommit;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder issueTitle(final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueTitle issueTitle) {
        this.issueTitle = issueTitle;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder issueBody(final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueBody issueBody) {
        this.issueBody = issueBody;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder issueComment(final GitHubWebhookPublicMonitoringAlertWebhookAttributionIssueComment issueComment) {
        this.issueComment = issueComment;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder pullRequestTitle(final GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestTitle pullRequestTitle) {
        this.pullRequestTitle = pullRequestTitle;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder pullRequestBody(final GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestBody pullRequestBody) {
        this.pullRequestBody = pullRequestBody;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder pullRequestComment(final GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestComment pullRequestComment) {
        this.pullRequestComment = pullRequestComment;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder pullRequestReviewComment(final GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReviewComment pullRequestReviewComment) {
        this.pullRequestReviewComment = pullRequestReviewComment;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder pullRequestReview(final GitHubWebhookPublicMonitoringAlertWebhookAttributionPullRequestReview pullRequestReview) {
        this.pullRequestReview = pullRequestReview;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder pullRequestTimelineComment(final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog pullRequestTimelineComment) {
        this.pullRequestTimelineComment = pullRequestTimelineComment;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder discussionTitle(final GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionTitle discussionTitle) {
        this.discussionTitle = discussionTitle;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder discussionBody(final GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionBody discussionBody) {
        this.discussionBody = discussionBody;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder discussionComment(final GitHubWebhookPublicMonitoringAlertWebhookAttributionDiscussionComment discussionComment) {
        this.discussionComment = discussionComment;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder commitMetadata(final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog commitMetadata) {
        this.commitMetadata = commitMetadata;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder commitComment(final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog commitComment) {
        this.commitComment = commitComment;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder actionsLog(final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog actionsLog) {
        this.actionsLog = actionsLog;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder gistBlob(final GitHubWebhookPublicMonitoringAlertWebhookAttributionActionsLog gistBlob) {
        this.gistBlob = gistBlob;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttributionBuilder method(final GitHubWebhookPublicMonitoringAlertWebhookAttributionMethod method) {
        this.method = method;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookAttribution build() {
        return new GitHubWebhookPublicMonitoringAlertWebhookAttribution(secretAuthor, committerEmail, commit, wikiCommit, issueTitle, issueBody, issueComment, pullRequestTitle, pullRequestBody, pullRequestComment, pullRequestReviewComment, pullRequestReview, pullRequestTimelineComment, discussionTitle, discussionBody, discussionComment, commitMetadata, commitComment, actionsLog, gistBlob, method);
    }
}
