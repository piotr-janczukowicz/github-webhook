package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectColumn(
        @Nullable Long afterId,
        String cardsUrl,
        Instant createdAt,
        long id,
        String name,
        String nodeId,
        String projectUrl,
        Instant updatedAt,
        String url) {
    public GitHubWebhookProjectColumn {
        requireNonNull(cardsUrl, "cardsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
