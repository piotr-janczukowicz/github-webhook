package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved(
        @Nullable String fullName,
        @Nullable Long id,
        @Nullable String name,
        @Nullable String nodeId,
        @JsonProperty("private") @Nullable Boolean privateValue) {}
