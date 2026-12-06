package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSimpleRepositoryBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String fullName;
    private GitHubWebhookSimpleUser owner;
    private boolean isPrivate;
    private String htmlUrl;
    private String description;
    private boolean fork;
    private String url;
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
    private String downloadsUrl;
    private String eventsUrl;
    private String forksUrl;
    private String gitCommitsUrl;
    private String gitRefsUrl;
    private String gitTagsUrl;
    private String issueCommentUrl;
    private String issueEventsUrl;
    private String issuesUrl;
    private String keysUrl;
    private String labelsUrl;
    private String languagesUrl;
    private String mergesUrl;
    private String milestonesUrl;
    private String notificationsUrl;
    private String pullsUrl;
    private String releasesUrl;
    private String stargazersUrl;
    private String statusesUrl;
    private String subscribersUrl;
    private String subscriptionUrl;
    private String tagsUrl;
    private String teamsUrl;
    private String treesUrl;
    private String hooksUrl;

    private GitHubWebhookSimpleRepositoryBuilder() {}

    public static GitHubWebhookSimpleRepositoryBuilder builder() {
        return new GitHubWebhookSimpleRepositoryBuilder();
    }

    public static GitHubWebhookSimpleRepositoryBuilder builder(final GitHubWebhookSimpleRepository from) {
        return new GitHubWebhookSimpleRepositoryBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .fullName(from.fullName())
                .owner(from.owner())
                .isPrivate(from.isPrivate())
                .htmlUrl(from.htmlUrl())
                .description(from.description())
                .fork(from.fork())
                .url(from.url())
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
                .downloadsUrl(from.downloadsUrl())
                .eventsUrl(from.eventsUrl())
                .forksUrl(from.forksUrl())
                .gitCommitsUrl(from.gitCommitsUrl())
                .gitRefsUrl(from.gitRefsUrl())
                .gitTagsUrl(from.gitTagsUrl())
                .issueCommentUrl(from.issueCommentUrl())
                .issueEventsUrl(from.issueEventsUrl())
                .issuesUrl(from.issuesUrl())
                .keysUrl(from.keysUrl())
                .labelsUrl(from.labelsUrl())
                .languagesUrl(from.languagesUrl())
                .mergesUrl(from.mergesUrl())
                .milestonesUrl(from.milestonesUrl())
                .notificationsUrl(from.notificationsUrl())
                .pullsUrl(from.pullsUrl())
                .releasesUrl(from.releasesUrl())
                .stargazersUrl(from.stargazersUrl())
                .statusesUrl(from.statusesUrl())
                .subscribersUrl(from.subscribersUrl())
                .subscriptionUrl(from.subscriptionUrl())
                .tagsUrl(from.tagsUrl())
                .teamsUrl(from.teamsUrl())
                .treesUrl(from.treesUrl())
                .hooksUrl(from.hooksUrl());
    }

    public GitHubWebhookSimpleRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookSimpleRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookSimpleRepository build() {
        return new GitHubWebhookSimpleRepository(id, nodeId, name, fullName, owner, isPrivate, htmlUrl, description, fork, url, archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, downloadsUrl, eventsUrl, forksUrl, gitCommitsUrl, gitRefsUrl, gitTagsUrl, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, notificationsUrl, pullsUrl, releasesUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, hooksUrl);
    }
}
