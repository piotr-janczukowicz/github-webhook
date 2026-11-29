package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDiscussionCategory(
        Instant createdAt,
        String description,
        String emoji,
        long id,
        boolean isAnswerable,
        String name,
        @Nullable String nodeId,
        long repositoryId,
        String slug,

        Instant updatedAt) {
    public GitHubWebhookDiscussionCategory {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(description, "description");
        requireNonNull(emoji, "emoji");
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(updatedAt, "updatedAt");
    }
}
