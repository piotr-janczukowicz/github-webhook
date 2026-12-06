package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;

@Generated
public final class GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder {

    private String archiveUrl;
    private String assigneesUrl;
    private String blobsUrl;
    private String branchesUrl;
    private String collaboratorsUrl;
    private String commentsUrl;
    private String commitsUrl;
    private String compareUrl;
    private String contentsUrl;
    private String contributorsUrl;
    private String deploymentsUrl;
    private String description;
    private String downloadsUrl;
    private String eventsUrl;
    private boolean fork;
    private String forksUrl;
    private String fullName;
    private String gitCommitsUrl;
    private String gitRefsUrl;
    private String gitTagsUrl;
    private String hooksUrl;
    private String htmlUrl;
    private long id;
    private String issueCommentUrl;
    private String issueEventsUrl;
    private String issuesUrl;
    private String keysUrl;
    private String labelsUrl;
    private String languagesUrl;
    private String mergesUrl;
    private String milestonesUrl;
    private String name;
    private String nodeId;
    private String notificationsUrl;
    private GitHubWebhookUserWithoutViewType owner;
    private boolean isPrivate;
    private String pullsUrl;
    private String releasesUrl;
    private String stargazersUrl;
    private String statusesUrl;
    private String subscribersUrl;
    private String subscriptionUrl;
    private String tagsUrl;
    private String teamsUrl;
    private String treesUrl;
    private String url;

    private GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder() {}

    public static GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder builder() {
        return new GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder();
    }

    public static GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder builder(final GitHubWebhookWorkflowRunInProgressWorkflowRunRepository from) {
        return new GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder()
                .archiveUrl(from.archiveUrl())
                .assigneesUrl(from.assigneesUrl())
                .blobsUrl(from.blobsUrl())
                .branchesUrl(from.branchesUrl())
                .collaboratorsUrl(from.collaboratorsUrl())
                .commentsUrl(from.commentsUrl())
                .commitsUrl(from.commitsUrl())
                .compareUrl(from.compareUrl())
                .contentsUrl(from.contentsUrl())
                .contributorsUrl(from.contributorsUrl())
                .deploymentsUrl(from.deploymentsUrl())
                .description(from.description())
                .downloadsUrl(from.downloadsUrl())
                .eventsUrl(from.eventsUrl())
                .fork(from.fork())
                .forksUrl(from.forksUrl())
                .fullName(from.fullName())
                .gitCommitsUrl(from.gitCommitsUrl())
                .gitRefsUrl(from.gitRefsUrl())
                .gitTagsUrl(from.gitTagsUrl())
                .hooksUrl(from.hooksUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .issueCommentUrl(from.issueCommentUrl())
                .issueEventsUrl(from.issueEventsUrl())
                .issuesUrl(from.issuesUrl())
                .keysUrl(from.keysUrl())
                .labelsUrl(from.labelsUrl())
                .languagesUrl(from.languagesUrl())
                .mergesUrl(from.mergesUrl())
                .milestonesUrl(from.milestonesUrl())
                .name(from.name())
                .nodeId(from.nodeId())
                .notificationsUrl(from.notificationsUrl())
                .owner(from.owner())
                .isPrivate(from.isPrivate())
                .pullsUrl(from.pullsUrl())
                .releasesUrl(from.releasesUrl())
                .stargazersUrl(from.stargazersUrl())
                .statusesUrl(from.statusesUrl())
                .subscribersUrl(from.subscribersUrl())
                .subscriptionUrl(from.subscriptionUrl())
                .tagsUrl(from.tagsUrl())
                .teamsUrl(from.teamsUrl())
                .treesUrl(from.treesUrl())
                .url(from.url());
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder owner(final GitHubWebhookUserWithoutViewType owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressWorkflowRunRepository build() {
        return new GitHubWebhookWorkflowRunInProgressWorkflowRunRepository(archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, description, downloadsUrl, eventsUrl, fork, forksUrl, fullName, gitCommitsUrl, gitRefsUrl, gitTagsUrl, hooksUrl, htmlUrl, id, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, name, nodeId, notificationsUrl, owner, isPrivate, pullsUrl, releasesUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, url);
    }
}
