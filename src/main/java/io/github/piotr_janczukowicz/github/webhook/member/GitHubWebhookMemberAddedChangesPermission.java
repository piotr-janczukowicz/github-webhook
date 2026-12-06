package io.github.piotr_janczukowicz.github.webhook.member;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookMemberAddedChangesPermission(GitHubWebhookMemberAddedChangesPermissionTo to) {
    public GitHubWebhookMemberAddedChangesPermission {
        requireNonNull(to, "to");
    }
}
