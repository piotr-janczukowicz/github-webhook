package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookForkRepositoryBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String fullName;
    private GitHubWebhookLicenseSimple license;
    private GitHubWebhookSimpleUser organization;
    private int forks;
    private GitHubWebhookRepositoryPermissions permissions;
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
    private String gitUrl;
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
    private String sshUrl;
    private String stargazersUrl;
    private String statusesUrl;
    private String subscribersUrl;
    private String subscriptionUrl;
    private String tagsUrl;
    private String teamsUrl;
    private String treesUrl;
    private String cloneUrl;
    private String mirrorUrl;
    private String hooksUrl;
    private String svnUrl;
    private String homepage;
    private String language;
    private int forksCount;
    private int stargazersCount;
    private int watchersCount;
    private long size;
    private String defaultBranch;
    private int openIssuesCount;
    private Boolean isTemplate;
    private List<String> topics;
    private Map<String, Object> customProperties;
    private boolean hasIssues;
    private boolean hasProjects;
    private boolean hasWiki;
    private boolean hasPages;
    private boolean hasDownloads;
    private Boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy;
    private boolean archived;
    private boolean disabled;
    private String visibility;
    private Instant pushedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean allowRebaseMerge;
    private GitHubWebhookRepositoryTemplateRepository templateRepository;
    private String tempCloneToken;
    private Boolean allowSquashMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private Boolean allowUpdateBranch;
    private GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle;
    private GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle;
    private GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage;
    private Boolean allowMergeCommit;
    private Boolean allowForking;
    private Boolean webCommitSignoffRequired;
    private Integer subscribersCount;
    private Integer networkCount;
    private int openIssues;
    private int watchers;
    private Instant starredAt;
    private Boolean anonymousAccessEnabled;

    private GitHubWebhookForkRepositoryBuilder() {}

    public static GitHubWebhookForkRepositoryBuilder builder() {
        return new GitHubWebhookForkRepositoryBuilder();
    }

    public static GitHubWebhookForkRepositoryBuilder builder(final GitHubWebhookForkRepository from) {
        return new GitHubWebhookForkRepositoryBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .fullName(from.fullName())
                .license(from.license())
                .organization(from.organization())
                .forks(from.forks())
                .permissions(from.permissions())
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
                .gitUrl(from.gitUrl())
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
                .sshUrl(from.sshUrl())
                .stargazersUrl(from.stargazersUrl())
                .statusesUrl(from.statusesUrl())
                .subscribersUrl(from.subscribersUrl())
                .subscriptionUrl(from.subscriptionUrl())
                .tagsUrl(from.tagsUrl())
                .teamsUrl(from.teamsUrl())
                .treesUrl(from.treesUrl())
                .cloneUrl(from.cloneUrl())
                .mirrorUrl(from.mirrorUrl())
                .hooksUrl(from.hooksUrl())
                .svnUrl(from.svnUrl())
                .homepage(from.homepage())
                .language(from.language())
                .forksCount(from.forksCount())
                .stargazersCount(from.stargazersCount())
                .watchersCount(from.watchersCount())
                .size(from.size())
                .defaultBranch(from.defaultBranch())
                .openIssuesCount(from.openIssuesCount())
                .isTemplate(from.isTemplate())
                .topics(from.topics())
                .customProperties(from.customProperties())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasPages(from.hasPages())
                .hasDownloads(from.hasDownloads())
                .hasDiscussions(from.hasDiscussions())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .archived(from.archived())
                .disabled(from.disabled())
                .visibility(from.visibility())
                .pushedAt(from.pushedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .allowRebaseMerge(from.allowRebaseMerge())
                .templateRepository(from.templateRepository())
                .tempCloneToken(from.tempCloneToken())
                .allowSquashMerge(from.allowSquashMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .allowUpdateBranch(from.allowUpdateBranch())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .mergeCommitMessage(from.mergeCommitMessage())
                .allowMergeCommit(from.allowMergeCommit())
                .allowForking(from.allowForking())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .subscribersCount(from.subscribersCount())
                .networkCount(from.networkCount())
                .openIssues(from.openIssues())
                .watchers(from.watchers())
                .starredAt(from.starredAt())
                .anonymousAccessEnabled(from.anonymousAccessEnabled());
    }

    public GitHubWebhookForkRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder license(final GitHubWebhookLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder organization(final GitHubWebhookSimpleUser organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder permissions(final GitHubWebhookRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasDownloads(final boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder pullRequestCreationPolicy(final GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder disabled(final boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder templateRepository(final GitHubWebhookRepositoryTemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder tempCloneToken(final String tempCloneToken) {
        this.tempCloneToken = tempCloneToken;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder squashMergeCommitTitle(final GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder squashMergeCommitMessage(final GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder mergeCommitTitle(final GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder mergeCommitMessage(final GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder subscribersCount(final Integer subscribersCount) {
        this.subscribersCount = subscribersCount;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder networkCount(final Integer networkCount) {
        this.networkCount = networkCount;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubWebhookForkRepositoryBuilder anonymousAccessEnabled(final Boolean anonymousAccessEnabled) {
        this.anonymousAccessEnabled = anonymousAccessEnabled;
        return this;
    }

    public GitHubWebhookForkRepository build() {
        return new GitHubWebhookForkRepository(id, nodeId, name, fullName, license, organization, forks, permissions, owner, isPrivate, htmlUrl, description, fork, url, archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, downloadsUrl, eventsUrl, forksUrl, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, notificationsUrl, pullsUrl, releasesUrl, sshUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, cloneUrl, mirrorUrl, hooksUrl, svnUrl, homepage, language, forksCount, stargazersCount, watchersCount, size, defaultBranch, openIssuesCount, isTemplate, topics, customProperties, hasIssues, hasProjects, hasWiki, hasPages, hasDownloads, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, archived, disabled, visibility, pushedAt, createdAt, updatedAt, allowRebaseMerge, templateRepository, tempCloneToken, allowSquashMerge, allowAutoMerge, deleteBranchOnMerge, allowUpdateBranch, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, allowMergeCommit, allowForking, webCommitSignoffRequired, subscribersCount, networkCount, openIssues, watchers, starredAt, anonymousAccessEnabled);
    }
}
