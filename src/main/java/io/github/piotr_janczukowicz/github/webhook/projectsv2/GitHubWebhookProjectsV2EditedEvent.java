package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectsV2EditedEvent(
        GitHubWebhookProjectsV2EditedChanges changes,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        GitHubWebhookProjectsV2Project projectsV2,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookProjectsV2Event {
    public GitHubWebhookProjectsV2EditedEvent {
        requireNonNull(changes, "changes");
        requireNonNull(organization, "organization");
        requireNonNull(projectsV2, "projectsV2");
        requireNonNull(sender, "sender");
    }
}
