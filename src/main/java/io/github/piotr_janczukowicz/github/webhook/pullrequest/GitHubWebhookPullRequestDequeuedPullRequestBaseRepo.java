package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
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
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestDequeuedPullRequestBaseRepo(
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean allowForking,
        @Nullable Boolean allowMergeCommit,
        @Nullable Boolean allowRebaseMerge,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowUpdateBranch,
        String archiveUrl,
        boolean archived,
        String assigneesUrl,
        String blobsUrl,
        String branchesUrl,
        String cloneUrl,
        String collaboratorsUrl,
        String commentsUrl,
        String commitsUrl,
        String compareUrl,
        String contentsUrl,
        String contributorsUrl,
        Instant createdAt,
        String defaultBranch,
        @Nullable Boolean deleteBranchOnMerge,
        String deploymentsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable Boolean disabled,
        String downloadsUrl,
        String eventsUrl,
        boolean fork,
        int forks,
        int forksCount,
        String forksUrl,
        String fullName,
        String gitCommitsUrl,
        String gitRefsUrl,
        String gitTagsUrl,
        String gitUrl,
        boolean hasDownloads,
        boolean hasIssues,
        boolean hasPages,
        boolean hasProjects,
        boolean hasWiki,
        boolean hasDiscussions,
        @Nullable Boolean hasPullRequests,
        @Nullable GitHubWebhookRepositoryPullRequestCreationPolicy pullRequestCreationPolicy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String homepage,
        String hooksUrl,
        String htmlUrl,
        long id,
        @Nullable Boolean isTemplate,
        String issueCommentUrl,
        String issueEventsUrl,
        String issuesUrl,
        String keysUrl,
        String labelsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String language,
        String languagesUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookLicense license,
        @Nullable String masterBranch,
        @Nullable GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage,
        @Nullable GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle,
        String mergesUrl,
        String milestonesUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String mirrorUrl,
        String name,
        String nodeId,
        String notificationsUrl,
        int openIssues,
        int openIssuesCount,
        @Nullable String organization,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser owner,
        @Nullable GitHubWebhookRepositoryPermissions permissions,
        @JsonProperty("private") boolean privateValue,
        @JsonProperty("public") @Nullable Boolean publicValue,
        String pullsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant pushedAt,
        String releasesUrl,
        @Nullable String roleName,
        long size,
        @Nullable GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle,
        String sshUrl,
        @Nullable Integer stargazers,
        int stargazersCount,
        String stargazersUrl,
        String statusesUrl,
        String subscribersUrl,
        String subscriptionUrl,
        String svnUrl,
        String tagsUrl,
        String teamsUrl,
        List<String> topics,
        String treesUrl,
        Instant updatedAt,
        String url,
        @Nullable Boolean useSquashPrTitleAsDefault,
        GitHubWebhookRepositoryVisibility visibility,
        int watchers,
        int watchersCount,
        @Nullable Boolean webCommitSignoffRequired) {
    public GitHubWebhookPullRequestDequeuedPullRequestBaseRepo {
        requireNonNull(archiveUrl, "archiveUrl");
        requireNonNull(assigneesUrl, "assigneesUrl");
        requireNonNull(blobsUrl, "blobsUrl");
        requireNonNull(branchesUrl, "branchesUrl");
        requireNonNull(cloneUrl, "cloneUrl");
        requireNonNull(collaboratorsUrl, "collaboratorsUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(compareUrl, "compareUrl");
        requireNonNull(contentsUrl, "contentsUrl");
        requireNonNull(contributorsUrl, "contributorsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(defaultBranch, "defaultBranch");
        requireNonNull(deploymentsUrl, "deploymentsUrl");
        requireNonNull(downloadsUrl, "downloadsUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(forksUrl, "forksUrl");
        requireNonNull(fullName, "fullName");
        requireNonNull(gitCommitsUrl, "gitCommitsUrl");
        requireNonNull(gitRefsUrl, "gitRefsUrl");
        requireNonNull(gitTagsUrl, "gitTagsUrl");
        requireNonNull(gitUrl, "gitUrl");
        requireNonNull(hooksUrl, "hooksUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(issueCommentUrl, "issueCommentUrl");
        requireNonNull(issueEventsUrl, "issueEventsUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(keysUrl, "keysUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(languagesUrl, "languagesUrl");
        requireNonNull(mergesUrl, "mergesUrl");
        requireNonNull(milestonesUrl, "milestonesUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(notificationsUrl, "notificationsUrl");
        requireNonNull(pullsUrl, "pullsUrl");
        requireNonNull(releasesUrl, "releasesUrl");
        requireNonNull(sshUrl, "sshUrl");
        requireNonNull(stargazersUrl, "stargazersUrl");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(subscribersUrl, "subscribersUrl");
        requireNonNull(subscriptionUrl, "subscriptionUrl");
        requireNonNull(svnUrl, "svnUrl");
        requireNonNull(tagsUrl, "tagsUrl");
        requireNonNull(teamsUrl, "teamsUrl");
        requireNonNull(topics, "topics");
        requireNonNull(treesUrl, "treesUrl");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
        requireNonNull(visibility, "visibility");
    }
}
