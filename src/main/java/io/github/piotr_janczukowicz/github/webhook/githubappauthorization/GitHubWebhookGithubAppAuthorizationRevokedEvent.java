package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookGithubAppAuthorizationRevokedEvent(GitHubWebhookSimpleUser sender)
        implements GitHubWebhookGithubAppAuthorizationEvent {
    public GitHubWebhookGithubAppAuthorizationRevokedEvent {
        requireNonNull(sender, "sender");
    }
}
