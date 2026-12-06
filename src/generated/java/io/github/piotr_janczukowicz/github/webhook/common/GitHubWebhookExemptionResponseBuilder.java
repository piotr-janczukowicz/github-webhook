package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookExemptionResponseBuilder {

    private Long id;
    private Long reviewerId;
    private String reviewerLogin;
    private GitHubWebhookExemptionResponseStatus status;
    private String reviewerComment;
    private Instant createdAt;

    private GitHubWebhookExemptionResponseBuilder() {}

    public static GitHubWebhookExemptionResponseBuilder builder() {
        return new GitHubWebhookExemptionResponseBuilder();
    }

    public static GitHubWebhookExemptionResponseBuilder builder(final GitHubWebhookExemptionResponse from) {
        return new GitHubWebhookExemptionResponseBuilder()
                .id(from.id())
                .reviewerId(from.reviewerId())
                .reviewerLogin(from.reviewerLogin())
                .status(from.status())
                .reviewerComment(from.reviewerComment())
                .createdAt(from.createdAt());
    }

    public GitHubWebhookExemptionResponseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookExemptionResponseBuilder reviewerId(final Long reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitHubWebhookExemptionResponseBuilder reviewerLogin(final String reviewerLogin) {
        this.reviewerLogin = reviewerLogin;
        return this;
    }

    public GitHubWebhookExemptionResponseBuilder status(final GitHubWebhookExemptionResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookExemptionResponseBuilder reviewerComment(final String reviewerComment) {
        this.reviewerComment = reviewerComment;
        return this;
    }

    public GitHubWebhookExemptionResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookExemptionResponse build() {
        return new GitHubWebhookExemptionResponse(id, reviewerId, reviewerLogin, status, reviewerComment, createdAt);
    }
}
