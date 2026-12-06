package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookInstallationCreatedRepository(
        String fullName,
        long id,
        String name,
        String nodeId,
        @JsonProperty("private") boolean isPrivate) {
    public GitHubWebhookInstallationCreatedRepository {
        requireNonNull(fullName, "fullName");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
    }
}
