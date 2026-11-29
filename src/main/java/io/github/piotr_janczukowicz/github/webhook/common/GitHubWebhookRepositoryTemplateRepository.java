package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryTemplateRepository(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String name,
        @Nullable String fullName,
        @Nullable GitHubWebhookRepositoryTemplateRepositoryOwner owner,
        @JsonProperty("private") @Nullable Boolean privateValue,
        @Nullable String htmlUrl,
        @Nullable String description,
        @Nullable Boolean fork,
        @Nullable String url,
        @Nullable String archiveUrl,
        @Nullable String assigneesUrl,
        @Nullable String blobsUrl,
        @Nullable String branchesUrl,
        @Nullable String collaboratorsUrl,
        @Nullable String commentsUrl,
        @Nullable String commitsUrl,
        @Nullable String compareUrl,
        @Nullable String contentsUrl,
        @Nullable String contributorsUrl,
        @Nullable String deploymentsUrl,
        @Nullable String downloadsUrl,
        @Nullable String eventsUrl,
        @Nullable String forksUrl,
        @Nullable String gitCommitsUrl,
        @Nullable String gitRefsUrl,
        @Nullable String gitTagsUrl,
        @Nullable String gitUrl,
        @Nullable String issueCommentUrl,
        @Nullable String issueEventsUrl,
        @Nullable String issuesUrl,
        @Nullable String keysUrl,
        @Nullable String labelsUrl,
        @Nullable String languagesUrl,
        @Nullable String mergesUrl,
        @Nullable String milestonesUrl,
        @Nullable String notificationsUrl,
        @Nullable String pullsUrl,
        @Nullable String releasesUrl,
        @Nullable String sshUrl,
        @Nullable String stargazersUrl,
        @Nullable String statusesUrl,
        @Nullable String subscribersUrl,
        @Nullable String subscriptionUrl,
        @Nullable String tagsUrl,
        @Nullable String teamsUrl,
        @Nullable String treesUrl,
        @Nullable String cloneUrl,
        @Nullable String mirrorUrl,
        @Nullable String hooksUrl,
        @Nullable String svnUrl,
        @Nullable String homepage,
        @Nullable String language,
        @Nullable Integer forksCount,
        @Nullable Integer stargazersCount,
        @Nullable Integer watchersCount,
        @Nullable Long size,
        @Nullable String defaultBranch,
        @Nullable Integer openIssuesCount,
        @Nullable Boolean isTemplate,
        @Nullable List<String> topics,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasProjects,
        @Nullable Boolean hasWiki,
        @Nullable Boolean hasPages,
        @Nullable Boolean hasDownloads,
        @Nullable Boolean archived,
        @Nullable Boolean disabled,
        @Nullable String visibility,

        @Nullable Instant pushedAt,

        @Nullable Instant createdAt,

        @Nullable Instant updatedAt,

        @Nullable GitHubWebhookRepositoryTemplateRepositoryPermissions permissions,
        @Nullable Boolean allowRebaseMerge,
        @Nullable String tempCloneToken,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable Boolean allowUpdateBranch,
        @Nullable GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle,
        @Nullable GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle,
        @Nullable GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage,
        @Nullable Boolean allowMergeCommit,
        @Nullable Integer subscribersCount,
        @Nullable Integer networkCount) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code tempCloneToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubWebhookRepositoryTemplateRepository[id=" + id + ", nodeId=" + nodeId + ", name=" + name
                + ", fullName=" + fullName + ", owner=" + owner + ", privateValue=" + privateValue + ", htmlUrl="
                + htmlUrl + ", description=" + description + ", fork=" + fork + ", url=" + url + ", archiveUrl="
                + archiveUrl + ", assigneesUrl=" + assigneesUrl + ", blobsUrl=" + blobsUrl + ", branchesUrl="
                + branchesUrl + ", collaboratorsUrl=" + collaboratorsUrl + ", commentsUrl=" + commentsUrl
                + ", commitsUrl=" + commitsUrl + ", compareUrl=" + compareUrl + ", contentsUrl=" + contentsUrl
                + ", contributorsUrl=" + contributorsUrl + ", deploymentsUrl=" + deploymentsUrl + ", downloadsUrl="
                + downloadsUrl + ", eventsUrl=" + eventsUrl + ", forksUrl=" + forksUrl + ", gitCommitsUrl="
                + gitCommitsUrl + ", gitRefsUrl=" + gitRefsUrl + ", gitTagsUrl=" + gitTagsUrl + ", gitUrl=" + gitUrl
                + ", issueCommentUrl=" + issueCommentUrl + ", issueEventsUrl=" + issueEventsUrl + ", issuesUrl="
                + issuesUrl + ", keysUrl=" + keysUrl + ", labelsUrl=" + labelsUrl + ", languagesUrl=" + languagesUrl
                + ", mergesUrl=" + mergesUrl + ", milestonesUrl=" + milestonesUrl + ", notificationsUrl="
                + notificationsUrl + ", pullsUrl=" + pullsUrl + ", releasesUrl=" + releasesUrl + ", sshUrl=" + sshUrl
                + ", stargazersUrl=" + stargazersUrl + ", statusesUrl=" + statusesUrl + ", subscribersUrl="
                + subscribersUrl + ", subscriptionUrl=" + subscriptionUrl + ", tagsUrl=" + tagsUrl + ", teamsUrl="
                + teamsUrl + ", treesUrl=" + treesUrl + ", cloneUrl=" + cloneUrl + ", mirrorUrl=" + mirrorUrl
                + ", hooksUrl=" + hooksUrl + ", svnUrl=" + svnUrl + ", homepage=" + homepage + ", language=" + language
                + ", forksCount=" + forksCount + ", stargazersCount=" + stargazersCount + ", watchersCount="
                + watchersCount + ", size=" + size + ", defaultBranch=" + defaultBranch + ", openIssuesCount="
                + openIssuesCount + ", isTemplate=" + isTemplate + ", topics=" + topics + ", hasIssues=" + hasIssues
                + ", hasProjects=" + hasProjects + ", hasWiki=" + hasWiki + ", hasPages=" + hasPages + ", hasDownloads="
                + hasDownloads + ", archived=" + archived + ", disabled=" + disabled + ", visibility=" + visibility
                + ", pushedAt=" + pushedAt + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", permissions="
                + permissions + ", allowRebaseMerge=" + allowRebaseMerge
                + ", tempCloneToken=<redacted>, allowSquashMerge=" + allowSquashMerge + ", allowAutoMerge="
                + allowAutoMerge + ", deleteBranchOnMerge=" + deleteBranchOnMerge + ", allowUpdateBranch="
                + allowUpdateBranch + ", squashMergeCommitTitle=" + squashMergeCommitTitle
                + ", squashMergeCommitMessage=" + squashMergeCommitMessage + ", mergeCommitTitle=" + mergeCommitTitle
                + ", mergeCommitMessage=" + mergeCommitMessage + ", allowMergeCommit=" + allowMergeCommit
                + ", subscribersCount=" + subscribersCount + ", networkCount=" + networkCount + "]";
    }
}
