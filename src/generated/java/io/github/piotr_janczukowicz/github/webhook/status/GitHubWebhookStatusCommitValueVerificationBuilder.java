package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookStatusCommitValueVerificationBuilder {

    private String payload;
    private GitHubWebhookStatusCommitValueVerificationReason reason;
    private String signature;
    private boolean verified;
    private Instant verifiedAt;

    private GitHubWebhookStatusCommitValueVerificationBuilder() {}

    public static GitHubWebhookStatusCommitValueVerificationBuilder builder() {
        return new GitHubWebhookStatusCommitValueVerificationBuilder();
    }

    public static GitHubWebhookStatusCommitValueVerificationBuilder builder(final GitHubWebhookStatusCommitValueVerification from) {
        return new GitHubWebhookStatusCommitValueVerificationBuilder()
                .payload(from.payload())
                .reason(from.reason())
                .signature(from.signature())
                .verified(from.verified())
                .verifiedAt(from.verifiedAt());
    }

    public GitHubWebhookStatusCommitValueVerificationBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubWebhookStatusCommitValueVerificationBuilder reason(final GitHubWebhookStatusCommitValueVerificationReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookStatusCommitValueVerificationBuilder signature(final String signature) {
        this.signature = signature;
        return this;
    }

    public GitHubWebhookStatusCommitValueVerificationBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubWebhookStatusCommitValueVerificationBuilder verifiedAt(final Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public GitHubWebhookStatusCommitValueVerification build() {
        return new GitHubWebhookStatusCommitValueVerification(payload, reason, signature, verified, verifiedAt);
    }
}
