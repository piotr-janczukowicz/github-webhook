package io.github.piotr_janczukowicz.github.webhook.team;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookTeamEditedChangesRepositoryPermissions(
        GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom from) {
    public GitHubWebhookTeamEditedChangesRepositoryPermissions {
        requireNonNull(from, "from");
    }
}
