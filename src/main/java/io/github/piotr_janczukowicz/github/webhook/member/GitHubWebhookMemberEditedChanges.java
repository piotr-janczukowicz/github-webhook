package io.github.piotr_janczukowicz.github.webhook.member;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMemberEditedChangesPermission;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMemberEditedChanges(
        @Nullable GitHubWebhookIssuesEditedChangesBody oldPermission,
        @Nullable GitHubWebhookMemberEditedChangesPermission permission) {}
