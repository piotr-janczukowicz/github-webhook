package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectsV2EditedChanges(
        @Nullable GitHubWebhookMemberEditedChangesPermission description,
        @JsonProperty("public") @Nullable GitHubWebhookProjectsV2EditedChangesPublic publicValue,
        @Nullable GitHubWebhookMemberEditedChangesPermission shortDescription,
        @Nullable GitHubWebhookMemberEditedChangesPermission title) {}
