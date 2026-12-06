package io.github.piotr_janczukowicz.github.webhook.member;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookMemberAddedChanges(
        @Nullable GitHubWebhookMemberAddedChangesPermission permission,
        @Nullable GitHubWebhookMemberAddedChangesRoleName roleName) {}
