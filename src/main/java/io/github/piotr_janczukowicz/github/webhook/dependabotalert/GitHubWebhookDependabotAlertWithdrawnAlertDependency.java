package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertDependencyPackage;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookDependabotAlertWithdrawnAlertDependency(
        @JsonProperty("package") GitHubWebhookDependabotAlertFixedAlertDependencyPackage packageValue,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String manifestPath,
        @Nullable String versionRequirement,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDependabotAlertFixedAlertDependencyScope scope,
        @Nullable GitHubWebhookDependabotAlertFixedAlertDependencyRelationship relationship) {
    public GitHubWebhookDependabotAlertWithdrawnAlertDependency {
        requireNonNull(packageValue, "packageValue");
    }
}
