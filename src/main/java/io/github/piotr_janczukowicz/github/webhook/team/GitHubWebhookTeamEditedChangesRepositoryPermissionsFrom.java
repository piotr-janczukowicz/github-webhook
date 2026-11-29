package io.github.piotr_janczukowicz.github.webhook.team;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom(
        @Nullable Boolean admin,
        @Nullable Boolean pull,
        @Nullable Boolean push) {}
