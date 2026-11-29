package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
@RecordBuilder
public record GitHubWebhookExemptionRequest(
        @Nullable Long id,
        @Nullable Integer number,
        @Nullable Long repositoryId,
        @Nullable Long requesterId,
        @Nullable String requesterLogin,
        @Nullable GitHubWebhookExemptionRequestRequestType requestType,
        @Nullable GitHubWebhookExemptionRequestExemptionRequestData exemptionRequestData,
        @Nullable String resourceIdentifier,
        @Nullable GitHubWebhookExemptionRequestStatus status,
        @Nullable String requesterComment,
        @Nullable GitHubWebhookExemptionRequestMetadata metadata,
        @Nullable Instant expiresAt,
        @Nullable Instant createdAt,
        @Nullable List<GitHubWebhookExemptionResponse> responses,
        @Nullable String htmlUrl) {}
