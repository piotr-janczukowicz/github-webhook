package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestLabel(
        long id,
        String nodeId,
        String url,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String color,
        @JsonProperty("default") boolean defaultValue,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser archivedBy) {
    public GitHubWebhookPullRequestLabel {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(name, "name");
        requireNonNull(color, "color");
    }
}
