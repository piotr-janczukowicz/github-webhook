package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLicense;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryVisibility;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder {

    private Boolean allowAutoMerge;
    private Boolean allowForking;
    private Boolean allowMergeCommit;
    private Boolean allowRebaseMerge;
    private Boolean allowSquashMerge;
    private Boolean allowUpdateBranch;
    private String archiveUrl;
    private boolean archived;
    private String assigneesUrl;
    private String blobsUrl;
    private String branchesUrl;
    private String cloneUrl;
    private String collaboratorsUrl;
    private String commentsUrl;
    private String commitsUrl;
    private String compareUrl;
    private String contentsUrl;
    private String contributorsUrl;
    private Instant createdAt;
    private Map<String, Object> customProperties;
    private String defaultBranch;
    private Boolean deleteBranchOnMerge;
    private String deploymentsUrl;
    private String description;
    private Boolean disabled;
    private String downloadsUrl;
    private String eventsUrl;
    private boolean fork;
    private int forks;
    private int forksCount;
    private String forksUrl;
    private String fullName;
    private String gitCommitsUrl;
    private String gitRefsUrl;
    private String gitTagsUrl;
    private String gitUrl;
    private boolean hasDownloads;
    private boolean hasIssues;
    private boolean hasPages;
    private boolean hasProjects;
    private boolean hasWiki;
    private boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy;
    private String homepage;
    private String hooksUrl;
    private String htmlUrl;
    private long id;
    private Boolean isTemplate;
    private String issueCommentUrl;
    private String issueEventsUrl;
    private String issuesUrl;
    private String keysUrl;
    private String labelsUrl;
    private String language;
    private String languagesUrl;
    private GitHubWebhookLicense license;
    private String masterBranch;
    private String mergesUrl;
    private String milestonesUrl;
    private String mirrorUrl;
    private String name;
    private String nodeId;
    private String notificationsUrl;
    private int openIssues;
    private int openIssuesCount;
    private String organization;
    private GitHubWebhookUser owner;
    private GitHubWebhookRepositoryPermissions permissions;
    private boolean isPrivate;
    private Boolean isPublic;
    private String pullsUrl;
    private Instant pushedAt;
    private String releasesUrl;
    private String roleName;
    private long size;
    private String sshUrl;
    private Integer stargazers;
    private int stargazersCount;
    private String stargazersUrl;
    private String statusesUrl;
    private String subscribersUrl;
    private String subscriptionUrl;
    private String svnUrl;
    private String tagsUrl;
    private String teamsUrl;
    private List<String> topics;
    private String treesUrl;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookRepositoryVisibility visibility;
    private int watchers;
    private int watchersCount;
    private Boolean webCommitSignoffRequired;

    private GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder() {}

    public static GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder builder() {
        return new GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder();
    }

    public static GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder builder(final GitHubWebhookIssuesTransferredChangesNewRepository from) {
        return new GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder()
                .allowAutoMerge(from.allowAutoMerge())
                .allowForking(from.allowForking())
                .allowMergeCommit(from.allowMergeCommit())
                .allowRebaseMerge(from.allowRebaseMerge())
                .allowSquashMerge(from.allowSquashMerge())
                .allowUpdateBranch(from.allowUpdateBranch())
                .archiveUrl(from.archiveUrl())
                .archived(from.archived())
                .assigneesUrl(from.assigneesUrl())
                .blobsUrl(from.blobsUrl())
                .branchesUrl(from.branchesUrl())
                .cloneUrl(from.cloneUrl())
                .collaboratorsUrl(from.collaboratorsUrl())
                .commentsUrl(from.commentsUrl())
                .commitsUrl(from.commitsUrl())
                .compareUrl(from.compareUrl())
                .contentsUrl(from.contentsUrl())
                .contributorsUrl(from.contributorsUrl())
                .createdAt(from.createdAt())
                .customProperties(from.customProperties())
                .defaultBranch(from.defaultBranch())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .deploymentsUrl(from.deploymentsUrl())
                .description(from.description())
                .disabled(from.disabled())
                .downloadsUrl(from.downloadsUrl())
                .eventsUrl(from.eventsUrl())
                .fork(from.fork())
                .forks(from.forks())
                .forksCount(from.forksCount())
                .forksUrl(from.forksUrl())
                .fullName(from.fullName())
                .gitCommitsUrl(from.gitCommitsUrl())
                .gitRefsUrl(from.gitRefsUrl())
                .gitTagsUrl(from.gitTagsUrl())
                .gitUrl(from.gitUrl())
                .hasDownloads(from.hasDownloads())
                .hasIssues(from.hasIssues())
                .hasPages(from.hasPages())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasDiscussions(from.hasDiscussions())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .homepage(from.homepage())
                .hooksUrl(from.hooksUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .isTemplate(from.isTemplate())
                .issueCommentUrl(from.issueCommentUrl())
                .issueEventsUrl(from.issueEventsUrl())
                .issuesUrl(from.issuesUrl())
                .keysUrl(from.keysUrl())
                .labelsUrl(from.labelsUrl())
                .language(from.language())
                .languagesUrl(from.languagesUrl())
                .license(from.license())
                .masterBranch(from.masterBranch())
                .mergesUrl(from.mergesUrl())
                .milestonesUrl(from.milestonesUrl())
                .mirrorUrl(from.mirrorUrl())
                .name(from.name())
                .nodeId(from.nodeId())
                .notificationsUrl(from.notificationsUrl())
                .openIssues(from.openIssues())
                .openIssuesCount(from.openIssuesCount())
                .organization(from.organization())
                .owner(from.owner())
                .permissions(from.permissions())
                .isPrivate(from.isPrivate())
                .isPublic(from.isPublic())
                .pullsUrl(from.pullsUrl())
                .pushedAt(from.pushedAt())
                .releasesUrl(from.releasesUrl())
                .roleName(from.roleName())
                .size(from.size())
                .sshUrl(from.sshUrl())
                .stargazers(from.stargazers())
                .stargazersCount(from.stargazersCount())
                .stargazersUrl(from.stargazersUrl())
                .statusesUrl(from.statusesUrl())
                .subscribersUrl(from.subscribersUrl())
                .subscriptionUrl(from.subscriptionUrl())
                .svnUrl(from.svnUrl())
                .tagsUrl(from.tagsUrl())
                .teamsUrl(from.teamsUrl())
                .topics(from.topics())
                .treesUrl(from.treesUrl())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .visibility(from.visibility())
                .watchers(from.watchers())
                .watchersCount(from.watchersCount())
                .webCommitSignoffRequired(from.webCommitSignoffRequired());
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder disabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasDownloads(final boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasDiscussions(final boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder pullRequestCreationPolicy(final GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder license(final GitHubWebhookLicense license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder permissions(final GitHubWebhookRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder stargazers(final Integer stargazers) {
        this.stargazers = stargazers;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder visibility(final GitHubWebhookRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepositoryBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewRepository build() {
        return new GitHubWebhookIssuesTransferredChangesNewRepository(allowAutoMerge, allowForking, allowMergeCommit, allowRebaseMerge, allowSquashMerge, allowUpdateBranch, archiveUrl, archived, assigneesUrl, blobsUrl, branchesUrl, cloneUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, createdAt, customProperties, defaultBranch, deleteBranchOnMerge, deploymentsUrl, description, disabled, downloadsUrl, eventsUrl, fork, forks, forksCount, forksUrl, fullName, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, hasDownloads, hasIssues, hasPages, hasProjects, hasWiki, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, homepage, hooksUrl, htmlUrl, id, isTemplate, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, language, languagesUrl, license, masterBranch, mergesUrl, milestonesUrl, mirrorUrl, name, nodeId, notificationsUrl, openIssues, openIssuesCount, organization, owner, permissions, isPrivate, isPublic, pullsUrl, pushedAt, releasesUrl, roleName, size, sshUrl, stargazers, stargazersCount, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, svnUrl, tagsUrl, teamsUrl, topics, treesUrl, updatedAt, url, visibility, watchers, watchersCount, webCommitSignoffRequired);
    }
}
