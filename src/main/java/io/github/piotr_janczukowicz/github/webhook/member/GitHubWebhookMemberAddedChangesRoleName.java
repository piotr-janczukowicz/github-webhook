package io.github.piotr_janczukowicz.github.webhook.member;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookMemberAddedChangesRoleName(String to) {
    public GitHubWebhookMemberAddedChangesRoleName {
        requireNonNull(to, "to");
    }
}
