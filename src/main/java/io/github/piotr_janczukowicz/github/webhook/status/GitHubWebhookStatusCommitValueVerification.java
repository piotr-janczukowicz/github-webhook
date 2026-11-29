package io.github.piotr_janczukowicz.github.webhook.status;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookStatusCommitValueVerification(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String payload,
        GitHubWebhookStatusCommitValueVerificationReason reason,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String signature,
        boolean verified,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant verifiedAt) {
    public GitHubWebhookStatusCommitValueVerification {
        requireNonNull(reason, "reason");
    }
}
