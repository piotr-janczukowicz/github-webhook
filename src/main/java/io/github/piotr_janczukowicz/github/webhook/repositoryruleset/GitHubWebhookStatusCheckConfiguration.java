package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookStatusCheckConfiguration(
        String context, @Nullable Long integrationId) {
    public GitHubWebhookStatusCheckConfiguration {
        requireNonNull(context, "context");
    }
}
