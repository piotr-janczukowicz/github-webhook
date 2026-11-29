package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentWorkflowRunHeadRepository(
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
        @Nullable String description,
        @Nullable String downloadsUrl,
        @Nullable String eventsUrl,
        @Nullable Boolean fork,
        @Nullable String forksUrl,
        @Nullable String fullName,
        @Nullable String gitCommitsUrl,
        @Nullable String gitRefsUrl,
        @Nullable String gitTagsUrl,
        @Nullable String hooksUrl,
        @Nullable String htmlUrl,
        @Nullable Long id,
        @Nullable String issueCommentUrl,
        @Nullable String issueEventsUrl,
        @Nullable String issuesUrl,
        @Nullable String keysUrl,
        @Nullable String labelsUrl,
        @Nullable String languagesUrl,
        @Nullable String mergesUrl,
        @Nullable String milestonesUrl,
        @Nullable String name,
        @Nullable String nodeId,
        @Nullable String notificationsUrl,
        @Nullable GitHubWebhookDeploymentReviewApprovedApprover owner,
        @JsonProperty("private") @Nullable Boolean privateValue,
        @Nullable String pullsUrl,
        @Nullable String releasesUrl,
        @Nullable String stargazersUrl,
        @Nullable String statusesUrl,
        @Nullable String subscribersUrl,
        @Nullable String subscriptionUrl,
        @Nullable String tagsUrl,
        @Nullable String teamsUrl,
        @Nullable String treesUrl,
        @Nullable String url) {}
