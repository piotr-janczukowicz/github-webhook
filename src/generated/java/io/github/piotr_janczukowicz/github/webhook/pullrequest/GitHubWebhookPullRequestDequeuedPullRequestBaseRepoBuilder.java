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
public final class GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder {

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
    private Boolean useSquashPrTitleAsDefault;
    private GitHubWebhookRepositoryVisibility visibility;
    private int watchers;
    private int watchersCount;
    private Boolean webCommitSignoffRequired;

    private GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder() {}

    public static GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder builder() {
        return new GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder();
    }

    public static GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder builder(final GitHubWebhookPullRequestDequeuedPullRequestBaseRepo from) {
        return new GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder()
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
                .useSquashPrTitleAsDefault(from.useSquashPrTitleAsDefault())
                .visibility(from.visibility())
                .watchers(from.watchers())
                .watchersCount(from.watchersCount())
                .webCommitSignoffRequired(from.webCommitSignoffRequired());
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder disabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasDownloads(final boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasDiscussions(final boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder pullRequestCreationPolicy(final GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder license(final GitHubWebhookLicense license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder mergeCommitMessage(final GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder mergeCommitTitle(final GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder owner(final GitHubWebhookUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder permissions(final GitHubWebhookRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder squashMergeCommitMessage(final GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder squashMergeCommitTitle(final GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder stargazers(final Integer stargazers) {
        this.stargazers = stargazers;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder useSquashPrTitleAsDefault(final Boolean useSquashPrTitleAsDefault) {
        this.useSquashPrTitleAsDefault = useSquashPrTitleAsDefault;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder visibility(final GitHubWebhookRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepoBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepo build() {
        return new GitHubWebhookPullRequestDequeuedPullRequestBaseRepo(allowAutoMerge, allowForking, allowMergeCommit, allowRebaseMerge, allowSquashMerge, allowUpdateBranch, archiveUrl, archived, assigneesUrl, blobsUrl, branchesUrl, cloneUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, createdAt, defaultBranch, deleteBranchOnMerge, deploymentsUrl, description, disabled, downloadsUrl, eventsUrl, fork, forks, forksCount, forksUrl, fullName, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, hasDownloads, hasIssues, hasPages, hasProjects, hasWiki, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, homepage, hooksUrl, htmlUrl, id, isTemplate, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, language, languagesUrl, license, masterBranch, mergeCommitMessage, mergeCommitTitle, mergesUrl, milestonesUrl, mirrorUrl, name, nodeId, notificationsUrl, openIssues, openIssuesCount, organization, owner, permissions, isPrivate, isPublic, pullsUrl, pushedAt, releasesUrl, roleName, size, squashMergeCommitMessage, squashMergeCommitTitle, sshUrl, stargazers, stargazersCount, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, svnUrl, tagsUrl, teamsUrl, topics, treesUrl, updatedAt, url, useSquashPrTitleAsDefault, visibility, watchers, watchersCount, webCommitSignoffRequired);
    }
}
