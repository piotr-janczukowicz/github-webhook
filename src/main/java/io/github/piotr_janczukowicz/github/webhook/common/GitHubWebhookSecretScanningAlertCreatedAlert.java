package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSecretScanningAlertCreatedAlert(
        @Nullable Integer number,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String locationsUrl,
        @Nullable GitHubWebhookSecretScanningAlertCreatedAlertResolution resolution,
        @Nullable Instant resolvedAt,
        @Nullable GitHubWebhookSimpleUser resolvedBy,
        @Nullable String resolutionComment,
        @Nullable String secretType,
        @Nullable String secretTypeDisplayName,
        @Nullable String provider,
        @Nullable String providerSlug,
        @Nullable GitHubWebhookSecretScanningAlertCreatedAlertSecretCategory secretCategory,
        @Nullable GitHubWebhookPublicMonitoringAlertWebhookValidity validity,
        @Nullable Boolean pushProtectionBypassed,
        @Nullable GitHubWebhookSimpleUser pushProtectionBypassedBy,
        @Nullable Instant pushProtectionBypassedAt,
        @Nullable GitHubWebhookSimpleUser pushProtectionBypassRequestReviewer,
        @Nullable String pushProtectionBypassRequestReviewerComment,
        @Nullable String pushProtectionBypassRequestComment,
        @Nullable String pushProtectionBypassRequestHtmlUrl,
        @Nullable Boolean publiclyLeaked,
        @Nullable Boolean multiRepo,
        @Nullable GitHubWebhookSimpleUser assignedTo,
        @Nullable String closureRequestComment,
        @Nullable String closureRequestReviewerComment,
        @Nullable GitHubWebhookSimpleUser closureRequestReviewer,
        @Nullable List<GitHubWebhookSecretScanningAlertCreatedAlertMetadata> metadata) {}
