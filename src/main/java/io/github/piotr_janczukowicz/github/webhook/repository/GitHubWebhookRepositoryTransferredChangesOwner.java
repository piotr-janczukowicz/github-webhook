package io.github.piotr_janczukowicz.github.webhook.repository;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryTransferredChangesOwner(GitHubWebhookRepositoryTransferredChangesOwnerFrom from) {
    public GitHubWebhookRepositoryTransferredChangesOwner {
        requireNonNull(from, "from");
    }
}
