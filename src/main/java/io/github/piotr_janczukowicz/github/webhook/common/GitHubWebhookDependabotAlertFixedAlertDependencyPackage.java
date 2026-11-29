package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDependabotAlertFixedAlertDependencyPackage(String ecosystem, String name) {
    public GitHubWebhookDependabotAlertFixedAlertDependencyPackage {
        requireNonNull(ecosystem, "ecosystem");
        requireNonNull(name, "name");
    }
}
