package io.github.piotr_janczukowicz.github.webhook.team;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookTeamEditedEvent(
        GitHubWebhookTeamEditedChanges changes,
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookRepository repository,
        GitHubWebhookSimpleUser sender,
        GitHubWebhookTeam team)
        implements GitHubWebhookTeamEvent {
    public GitHubWebhookTeamEditedEvent {
        requireNonNull(changes, "changes");
        requireNonNull(organization, "organization");
        requireNonNull(sender, "sender");
        requireNonNull(team, "team");
    }
}
