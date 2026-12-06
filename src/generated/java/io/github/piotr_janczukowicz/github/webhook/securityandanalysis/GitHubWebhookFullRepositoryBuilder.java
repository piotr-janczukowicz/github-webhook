package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookFullRepositorySecurityAndAnalysis;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLicenseSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookFullRepositoryBuilder {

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
    private boolean hasIssues;
    private boolean hasProjects;
    private boolean hasWiki;
    private boolean hasPages;
    private boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy;
    private boolean archived;
    private boolean disabled;
    private String visibility;
    private Instant pushedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubWebhookRepositoryPermissions permissions;
    private Boolean allowRebaseMerge;
    private GitHubWebhookRepository templateRepository;
    private String tempCloneToken;
    private Boolean allowSquashMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private Boolean allowMergeCommit;
    private Boolean allowUpdateBranch;
    private GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle;
    private GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle;
    private GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage;
    private Boolean allowForking;
    private Boolean webCommitSignoffRequired;
    private int subscribersCount;
    private int networkCount;
    private GitHubWebhookLicenseSimple license;
    private GitHubWebhookSimpleUser organization;
    private GitHubWebhookRepository parent;
    private GitHubWebhookRepository source;
    private int forks;
    private String masterBranch;
    private int openIssues;
    private int watchers;
    private Boolean anonymousAccessEnabled;
    private GitHubWebhookCodeOfConductSimple codeOfConduct;
    private GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis;
    private Map<String, Object> customProperties;

    private GitHubWebhookFullRepositoryBuilder() {}

    public static GitHubWebhookFullRepositoryBuilder builder() {
        return new GitHubWebhookFullRepositoryBuilder();
    }

    public static GitHubWebhookFullRepositoryBuilder builder(final GitHubWebhookFullRepository from) {
        return new GitHubWebhookFullRepositoryBuilder()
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
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasPages(from.hasPages())
                .hasDiscussions(from.hasDiscussions())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .archived(from.archived())
                .disabled(from.disabled())
                .visibility(from.visibility())
                .pushedAt(from.pushedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .permissions(from.permissions())
                .allowRebaseMerge(from.allowRebaseMerge())
                .templateRepository(from.templateRepository())
                .tempCloneToken(from.tempCloneToken())
                .allowSquashMerge(from.allowSquashMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .allowMergeCommit(from.allowMergeCommit())
                .allowUpdateBranch(from.allowUpdateBranch())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .mergeCommitMessage(from.mergeCommitMessage())
                .allowForking(from.allowForking())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .subscribersCount(from.subscribersCount())
                .networkCount(from.networkCount())
                .license(from.license())
                .organization(from.organization())
                .parent(from.parent())
                .source(from.source())
                .forks(from.forks())
                .masterBranch(from.masterBranch())
                .openIssues(from.openIssues())
                .watchers(from.watchers())
                .anonymousAccessEnabled(from.anonymousAccessEnabled())
                .codeOfConduct(from.codeOfConduct())
                .securityAndAnalysis(from.securityAndAnalysis())
                .customProperties(from.customProperties());
    }

    public GitHubWebhookFullRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hasDiscussions(final boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder pullRequestCreationPolicy(final GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder disabled(final boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder permissions(final GitHubWebhookRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder templateRepository(final GitHubWebhookRepository templateRepository) {
        this.templateRepository = templateRepository;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder tempCloneToken(final String tempCloneToken) {
        this.tempCloneToken = tempCloneToken;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder squashMergeCommitTitle(final GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder squashMergeCommitMessage(final GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder mergeCommitTitle(final GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder mergeCommitMessage(final GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder subscribersCount(final int subscribersCount) {
        this.subscribersCount = subscribersCount;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder networkCount(final int networkCount) {
        this.networkCount = networkCount;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder license(final GitHubWebhookLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder organization(final GitHubWebhookSimpleUser organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder parent(final GitHubWebhookRepository parent) {
        this.parent = parent;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder source(final GitHubWebhookRepository source) {
        this.source = source;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder anonymousAccessEnabled(final Boolean anonymousAccessEnabled) {
        this.anonymousAccessEnabled = anonymousAccessEnabled;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder codeOfConduct(final GitHubWebhookCodeOfConductSimple codeOfConduct) {
        this.codeOfConduct = codeOfConduct;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder securityAndAnalysis(final GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis) {
        this.securityAndAnalysis = securityAndAnalysis;
        return this;
    }

    public GitHubWebhookFullRepositoryBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubWebhookFullRepository build() {
        return new GitHubWebhookFullRepository(id, nodeId, name, fullName, owner, isPrivate, htmlUrl, description, fork, url, archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, downloadsUrl, eventsUrl, forksUrl, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, notificationsUrl, pullsUrl, releasesUrl, sshUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, cloneUrl, mirrorUrl, hooksUrl, svnUrl, homepage, language, forksCount, stargazersCount, watchersCount, size, defaultBranch, openIssuesCount, isTemplate, topics, hasIssues, hasProjects, hasWiki, hasPages, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, archived, disabled, visibility, pushedAt, createdAt, updatedAt, permissions, allowRebaseMerge, templateRepository, tempCloneToken, allowSquashMerge, allowAutoMerge, deleteBranchOnMerge, allowMergeCommit, allowUpdateBranch, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, allowForking, webCommitSignoffRequired, subscribersCount, networkCount, license, organization, parent, source, forks, masterBranch, openIssues, watchers, anonymousAccessEnabled, codeOfConduct, securityAndAnalysis, customProperties);
    }
}
