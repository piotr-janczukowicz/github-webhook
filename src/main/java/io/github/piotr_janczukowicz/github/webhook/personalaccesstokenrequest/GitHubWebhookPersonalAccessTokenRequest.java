package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPersonalAccessTokenRequest(
        long id,
        GitHubWebhookSimpleUser owner,
        GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsAdded,
        GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsUpgraded,
        GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsResult,
        GitHubWebhookPersonalAccessTokenRequestRepositorySelection repositorySelection,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer repositoryCount,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookInstallationCreatedRepository> repositories,

        Instant createdAt,

        long tokenId,
        String tokenName,
        boolean tokenExpired,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant tokenExpiresAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant tokenLastUsedAt) {
    public GitHubWebhookPersonalAccessTokenRequest {
        requireNonNull(owner, "owner");
        requireNonNull(permissionsAdded, "permissionsAdded");
        requireNonNull(permissionsUpgraded, "permissionsUpgraded");
        requireNonNull(permissionsResult, "permissionsResult");
        requireNonNull(repositorySelection, "repositorySelection");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(tokenName, "tokenName");
    }
}
