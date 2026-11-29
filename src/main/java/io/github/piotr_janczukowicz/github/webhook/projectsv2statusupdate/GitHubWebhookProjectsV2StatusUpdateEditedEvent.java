package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdate;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookProjectsV2StatusUpdateEditedEvent(
        @Nullable GitHubWebhookProjectsV2StatusUpdateEditedChanges changes,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookProjectsV2StatusUpdateEvent {
    public GitHubWebhookProjectsV2StatusUpdateEditedEvent {
        requireNonNull(organization, "organization");
        requireNonNull(projectsV2StatusUpdate, "projectsV2StatusUpdate");
        requireNonNull(sender, "sender");
    }
}
