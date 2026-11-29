package io.github.piotr_janczukowicz.github.webhook.meta;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMetaDeletedHook(
        boolean active,
        GitHubWebhookMetaDeletedHookConfig config,

        Instant createdAt,

        List<GitHubWebhookMetaDeletedHookEvent> events,
        long id,
        String name,
        String type,

        Instant updatedAt) {
    public GitHubWebhookMetaDeletedHook {
        requireNonNull(config, "config");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(events, "events");
        requireNonNull(name, "name");
        requireNonNull(type, "type");
        requireNonNull(updatedAt, "updatedAt");
    }
}
