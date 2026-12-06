package io.github.piotr_janczukowicz.github.webhook.status;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookStatusBranch(
        GitHubWebhookStatusBranchCommit commit,
        String name,
        @JsonProperty("protected") boolean isProtected) {
    public GitHubWebhookStatusBranch {
        requireNonNull(commit, "commit");
        requireNonNull(name, "name");
    }
}
