package io.github.piotr_janczukowicz.github.webhook.team;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookTeamEditedChangesRepositoryPermissions(
        GitHubWebhookTeamEditedChangesRepositoryPermissionsFrom from) {
    public GitHubWebhookTeamEditedChangesRepositoryPermissions {
        requireNonNull(from, "from");
    }
}
