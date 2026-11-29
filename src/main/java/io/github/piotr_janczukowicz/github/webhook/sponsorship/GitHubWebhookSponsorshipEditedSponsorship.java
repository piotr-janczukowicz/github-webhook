package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSponsorshipEditedSponsorship(
        Instant createdAt,

        @Nullable GitHubWebhookDeploymentReviewApprovedApprover maintainer,
        String nodeId,
        String privacyLevel,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser sponsor,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser sponsorable,
        GitHubWebhookSponsorshipTier tier) {
    public GitHubWebhookSponsorshipEditedSponsorship {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(privacyLevel, "privacyLevel");
        requireNonNull(tier, "tier");
    }
}
