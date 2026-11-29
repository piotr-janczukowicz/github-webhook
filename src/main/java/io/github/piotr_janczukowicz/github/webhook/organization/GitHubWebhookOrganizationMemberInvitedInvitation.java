package io.github.piotr_janczukowicz.github.webhook.organization;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookOrganizationMemberInvitedInvitation(
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String email,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant failedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String failedReason,
        long id,
        String invitationTeamsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser inviter,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String login,
        String nodeId,
        String role,
        double teamCount,
        @Nullable String invitationSource) {
    public GitHubWebhookOrganizationMemberInvitedInvitation {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(invitationTeamsUrl, "invitationTeamsUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(role, "role");
    }
}
