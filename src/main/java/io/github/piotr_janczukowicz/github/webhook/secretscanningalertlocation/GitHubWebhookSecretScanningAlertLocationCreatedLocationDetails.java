package io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSecretScanningAlertLocationCreatedLocationDetails(
        @Nullable String path,

        @Nullable Integer startLine,

        @Nullable Integer endLine,

        @Nullable Integer startColumn,

        @Nullable Integer endColumn,

        @Nullable String blobSha,
        @Nullable String blobUrl,
        @Nullable String commitSha,
        @Nullable String commitUrl,
        @Nullable String htmlUrl,
        @Nullable String pageUrl,
        @Nullable String issueTitleUrl,
        @Nullable String issueBodyUrl,
        @Nullable String issueCommentUrl,
        @Nullable String discussionTitleUrl,
        @Nullable String discussionBodyUrl,
        @Nullable String discussionCommentUrl,
        @Nullable String pullRequestTitleUrl,
        @Nullable String pullRequestBodyUrl,
        @Nullable String pullRequestCommentUrl,
        @Nullable String pullRequestReviewUrl,
        @Nullable String pullRequestReviewCommentUrl) {}
