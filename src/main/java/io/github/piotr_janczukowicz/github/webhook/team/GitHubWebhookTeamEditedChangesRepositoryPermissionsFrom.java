package io.github.piotr_janczukowicz.github.webhook.team;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom(
        @Nullable Boolean admin,
        @Nullable Boolean pull,
        @Nullable Boolean push) {}
