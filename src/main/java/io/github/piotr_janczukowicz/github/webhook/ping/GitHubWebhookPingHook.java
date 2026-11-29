package io.github.piotr_janczukowicz.github.webhook.ping;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPingHook(
        boolean active,
        @Nullable Long appId,
        GitHubWebhookPingHookConfig config,
        Instant createdAt,
        @Nullable String deliveriesUrl,
        List<String> events,
        long id,
        @Nullable GitHubWebhookHookResponse lastResponse,
        GitHubWebhookPingHookName name,
        @Nullable String pingUrl,
        @Nullable String testUrl,
        String type,
        Instant updatedAt,
        @Nullable String url) {
    public GitHubWebhookPingHook {
        requireNonNull(config, "config");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(events, "events");
        requireNonNull(name, "name");
        requireNonNull(type, "type");
        requireNonNull(updatedAt, "updatedAt");
    }
}
