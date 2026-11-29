package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookLabel(
        String color,
        @JsonProperty("default") boolean defaultValue,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        long id,
        String name,
        String nodeId,
        String url) {
    public GitHubWebhookLabel {
        requireNonNull(color, "color");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
    }
}
