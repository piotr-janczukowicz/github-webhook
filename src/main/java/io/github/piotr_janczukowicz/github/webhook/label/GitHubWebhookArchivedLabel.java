package io.github.piotr_janczukowicz.github.webhook.label;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookArchivedLabel(
        String color,
        @JsonProperty("default") boolean defaultValue,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        Instant archivedAt,
        GitHubWebhookSimpleUser archivedBy,
        long id,
        String name,
        String nodeId,
        String url) {
    public GitHubWebhookArchivedLabel {
        requireNonNull(color, "color");
        requireNonNull(archivedAt, "archivedAt");
        requireNonNull(archivedBy, "archivedBy");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
    }
}
