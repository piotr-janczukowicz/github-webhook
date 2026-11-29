package io.github.piotr_janczukowicz.github.webhook.team;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookTeamEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody description,
        @Nullable GitHubWebhookIssuesEditedChangesBody name,
        @Nullable GitHubWebhookIssuesEditedChangesBody privacy,
        @Nullable GitHubWebhookIssuesEditedChangesBody notificationSetting,
        @Nullable GitHubWebhookTeamEditedChangesRepository repository) {}
