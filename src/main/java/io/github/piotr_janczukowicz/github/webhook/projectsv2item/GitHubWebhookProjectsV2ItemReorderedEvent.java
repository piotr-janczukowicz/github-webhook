package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectsV2ItemReorderedEvent(
        GitHubWebhookProjectsV2ItemReorderedChanges changes,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        GitHubWebhookProjectsV2Item projectsV2Item,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookProjectsV2ItemEvent {
    public GitHubWebhookProjectsV2ItemReorderedEvent {
        requireNonNull(changes, "changes");
        requireNonNull(organization, "organization");
        requireNonNull(projectsV2Item, "projectsV2Item");
        requireNonNull(sender, "sender");
    }
}
