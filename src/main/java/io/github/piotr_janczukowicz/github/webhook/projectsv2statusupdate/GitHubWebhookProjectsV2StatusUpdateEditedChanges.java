package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookProjectsV2StatusUpdateEditedChanges(
        @Nullable GitHubWebhookMemberEditedChangesPermission body,
        @Nullable GitHubWebhookProjectsV2StatusUpdateEditedChangesStatus status,
        @Nullable GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate startDate,
        @Nullable GitHubWebhookProjectsV2StatusUpdateEditedChangesStartDate targetDate) {}
