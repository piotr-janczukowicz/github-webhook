package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLicense;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryVisibility;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder {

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
    private GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage;
    private GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle;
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
    private GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle;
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

    private GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder() {}

    public static GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder builder() {
        return new GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder();
    }

    public static GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder builder(final GitHubWebhookPullRequestLockedPullRequestBaseRepo from) {
        return new GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder()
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
                .mergeCommitMessage(from.mergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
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
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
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

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder disabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasDownloads(final boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasDiscussions(final boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder pullRequestCreationPolicy(final GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder license(final GitHubWebhookLicense license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder mergeCommitMessage(final GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder mergeCommitTitle(final GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder permissions(final GitHubWebhookRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder squashMergeCommitMessage(final GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder squashMergeCommitTitle(final GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder stargazers(final Integer stargazers) {
        this.stargazers = stargazers;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder visibility(final GitHubWebhookRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepoBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestBaseRepo build() {
        return new GitHubWebhookPullRequestLockedPullRequestBaseRepo(allowAutoMerge, allowForking, allowMergeCommit, allowRebaseMerge, allowSquashMerge, allowUpdateBranch, archiveUrl, archived, assigneesUrl, blobsUrl, branchesUrl, cloneUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, createdAt, defaultBranch, deleteBranchOnMerge, deploymentsUrl, description, disabled, downloadsUrl, eventsUrl, fork, forks, forksCount, forksUrl, fullName, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, hasDownloads, hasIssues, hasPages, hasProjects, hasWiki, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, homepage, hooksUrl, htmlUrl, id, isTemplate, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, language, languagesUrl, license, masterBranch, mergeCommitMessage, mergeCommitTitle, mergesUrl, milestonesUrl, mirrorUrl, name, nodeId, notificationsUrl, openIssues, openIssuesCount, organization, owner, permissions, isPrivate, isPublic, pullsUrl, pushedAt, releasesUrl, roleName, size, squashMergeCommitMessage, squashMergeCommitTitle, sshUrl, stargazers, stargazersCount, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, svnUrl, tagsUrl, teamsUrl, topics, treesUrl, updatedAt, url, visibility, watchers, watchersCount, webCommitSignoffRequired);
    }
}
