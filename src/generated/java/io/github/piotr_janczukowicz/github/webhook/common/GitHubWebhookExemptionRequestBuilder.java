package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookExemptionRequestBuilder {

    private Long id;
    private Integer number;
    private Long repositoryId;
    private Long requesterId;
    private String requesterLogin;
    private GitHubWebhookExemptionRequestRequestType requestType;
    private GitHubWebhookExemptionRequestData exemptionRequestData;
    private String resourceIdentifier;
    private GitHubWebhookExemptionRequestStatus status;
    private String requesterComment;
    private GitHubWebhookExemptionRequestMetadata metadata;
    private Instant expiresAt;
    private Instant createdAt;
    private List<GitHubWebhookExemptionResponse> responses;
    private String htmlUrl;

    private GitHubWebhookExemptionRequestBuilder() {}

    public static GitHubWebhookExemptionRequestBuilder builder() {
        return new GitHubWebhookExemptionRequestBuilder();
    }

    public static GitHubWebhookExemptionRequestBuilder builder(final GitHubWebhookExemptionRequest from) {
        return new GitHubWebhookExemptionRequestBuilder()
                .id(from.id())
                .number(from.number())
                .repositoryId(from.repositoryId())
                .requesterId(from.requesterId())
                .requesterLogin(from.requesterLogin())
                .requestType(from.requestType())
                .exemptionRequestData(from.exemptionRequestData())
                .resourceIdentifier(from.resourceIdentifier())
                .status(from.status())
                .requesterComment(from.requesterComment())
                .metadata(from.metadata())
                .expiresAt(from.expiresAt())
                .createdAt(from.createdAt())
                .responses(from.responses())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookExemptionRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder requesterId(final Long requesterId) {
        this.requesterId = requesterId;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder requesterLogin(final String requesterLogin) {
        this.requesterLogin = requesterLogin;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder requestType(final GitHubWebhookExemptionRequestRequestType requestType) {
        this.requestType = requestType;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder exemptionRequestData(final GitHubWebhookExemptionRequestData exemptionRequestData) {
        this.exemptionRequestData = exemptionRequestData;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder resourceIdentifier(final String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder status(final GitHubWebhookExemptionRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder requesterComment(final String requesterComment) {
        this.requesterComment = requesterComment;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder metadata(final GitHubWebhookExemptionRequestMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder responses(final List<GitHubWebhookExemptionResponse> responses) {
        this.responses = responses;
        return this;
    }

    public GitHubWebhookExemptionRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookExemptionRequest build() {
        return new GitHubWebhookExemptionRequest(id, number, repositoryId, requesterId, requesterLogin, requestType, exemptionRequestData, resourceIdentifier, status, requesterComment, metadata, expiresAt, createdAt, responses, htmlUrl);
    }
}
