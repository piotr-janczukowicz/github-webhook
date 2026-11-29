package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertDependencyPackage;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDependabotAlertFixedAlertDependency(
        @JsonProperty("package") @Nullable GitHubWebhookDependabotAlertFixedAlertDependencyPackage packageValue,
        @Nullable String manifestPath,
        @Nullable String versionRequirement,
        @Nullable GitHubWebhookDependabotAlertFixedAlertDependencyScope scope,
        @Nullable GitHubWebhookDependabotAlertFixedAlertDependencyRelationship relationship) {}
