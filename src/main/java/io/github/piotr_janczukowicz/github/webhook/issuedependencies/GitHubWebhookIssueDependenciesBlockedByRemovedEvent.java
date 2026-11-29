package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssueDependenciesBlockedByRemovedEvent(
        @Nullable Long blockedIssueId,

        @Nullable GitHubWebhookIssue blockedIssue,

        @Nullable Long blockingIssueId,

        @Nullable GitHubWebhookIssue blockingIssue,
        @Nullable GitHubWebhookRepository blockingIssueRepo,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookIssueDependenciesEvent {
    public GitHubWebhookIssueDependenciesBlockedByRemovedEvent {
        requireNonNull(organization, "organization");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
    }
}
