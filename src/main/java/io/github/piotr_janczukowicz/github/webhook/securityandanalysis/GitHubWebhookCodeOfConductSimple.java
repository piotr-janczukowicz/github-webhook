package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeOfConductSimple(
        String url,
        String key,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl) {
    public GitHubWebhookCodeOfConductSimple {
        requireNonNull(url, "url");
        requireNonNull(key, "key");
        requireNonNull(name, "name");
    }
}
