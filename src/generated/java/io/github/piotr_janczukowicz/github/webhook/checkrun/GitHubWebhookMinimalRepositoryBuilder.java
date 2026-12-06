package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookFullRepositorySecurityAndAnalysis;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryTemplateRepositoryPermissions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookMinimalRepositoryBuilder {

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
    private Integer forksCount;
    private Integer stargazersCount;
    private Integer watchersCount;
    private Long size;
    private String defaultBranch;
    private Integer openIssuesCount;
    private Boolean isTemplate;
    private List<String> topics;
    private Boolean hasIssues;
    private Boolean hasProjects;
    private Boolean hasWiki;
    private Boolean hasPages;
    private Boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy;
    private Boolean archived;
    private Boolean disabled;
    private String visibility;
    private Instant pushedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubWebhookRepositoryTemplateRepositoryPermissions permissions;
    private String roleName;
    private String tempCloneToken;
    private Boolean deleteBranchOnMerge;
    private Integer subscribersCount;
    private Integer networkCount;
    private GitHubWebhookCodeOfConduct codeOfConduct;
    private GitHubWebhookMinimalRepositoryLicense license;
    private Integer forks;
    private Integer openIssues;
    private Integer watchers;
    private Boolean allowForking;
    private Boolean webCommitSignoffRequired;
    private GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis;
    private Map<String, Object> customProperties;

    private GitHubWebhookMinimalRepositoryBuilder() {}

    public static GitHubWebhookMinimalRepositoryBuilder builder() {
        return new GitHubWebhookMinimalRepositoryBuilder();
    }

    public static GitHubWebhookMinimalRepositoryBuilder builder(final GitHubWebhookMinimalRepository from) {
        return new GitHubWebhookMinimalRepositoryBuilder()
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
                .roleName(from.roleName())
                .tempCloneToken(from.tempCloneToken())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .subscribersCount(from.subscribersCount())
                .networkCount(from.networkCount())
                .codeOfConduct(from.codeOfConduct())
                .license(from.license())
                .forks(from.forks())
                .openIssues(from.openIssues())
                .watchers(from.watchers())
                .allowForking(from.allowForking())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .securityAndAnalysis(from.securityAndAnalysis())
                .customProperties(from.customProperties());
    }

    public GitHubWebhookMinimalRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder stargazersCount(final Integer stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder watchersCount(final Integer watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hasProjects(final Boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hasPages(final Boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder pullRequestCreationPolicy(final GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder disabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder permissions(final GitHubWebhookRepositoryTemplateRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder tempCloneToken(final String tempCloneToken) {
        this.tempCloneToken = tempCloneToken;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder subscribersCount(final Integer subscribersCount) {
        this.subscribersCount = subscribersCount;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder networkCount(final Integer networkCount) {
        this.networkCount = networkCount;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder codeOfConduct(final GitHubWebhookCodeOfConduct codeOfConduct) {
        this.codeOfConduct = codeOfConduct;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder license(final GitHubWebhookMinimalRepositoryLicense license) {
        this.license = license;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder forks(final Integer forks) {
        this.forks = forks;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder openIssues(final Integer openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder watchers(final Integer watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder securityAndAnalysis(final GitHubWebhookFullRepositorySecurityAndAnalysis securityAndAnalysis) {
        this.securityAndAnalysis = securityAndAnalysis;
        return this;
    }

    public GitHubWebhookMinimalRepositoryBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubWebhookMinimalRepository build() {
        return new GitHubWebhookMinimalRepository(id, nodeId, name, fullName, owner, isPrivate, htmlUrl, description, fork, url, archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, downloadsUrl, eventsUrl, forksUrl, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, notificationsUrl, pullsUrl, releasesUrl, sshUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, cloneUrl, mirrorUrl, hooksUrl, svnUrl, homepage, language, forksCount, stargazersCount, watchersCount, size, defaultBranch, openIssuesCount, isTemplate, topics, hasIssues, hasProjects, hasWiki, hasPages, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, archived, disabled, visibility, pushedAt, createdAt, updatedAt, permissions, roleName, tempCloneToken, deleteBranchOnMerge, subscribersCount, networkCount, codeOfConduct, license, forks, openIssues, watchers, allowForking, webCommitSignoffRequired, securityAndAnalysis, customProperties);
    }
}
