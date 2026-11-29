package io.github.piotr_janczukowicz.github.webhook.membership;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMembershipRemovedEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser member,
        GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookForkRepository repository,
        GitHubWebhookMembershipRemovedScope scope,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser sender,
        GitHubWebhookTeam team)
        implements GitHubWebhookMembershipEvent {
    public GitHubWebhookMembershipRemovedEvent {
        requireNonNull(organization, "organization");
        requireNonNull(scope, "scope");
        requireNonNull(team, "team");
    }
}
