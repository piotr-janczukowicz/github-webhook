package io.github.piotr_janczukowicz.github.webhook.json;

import io.github.piotr_janczukowicz.webhook.internal.WebhookJsonMappers;
import java.util.List;
import tools.jackson.databind.json.JsonMapper;

/**
 * The mapper that reads GitHub's webhook JSON, as {@link WebhookJsonMappers} builds it; GitHub writes every time in ISO
 * 8601 or in epoch seconds.
 */
public final class GitHubWebhookJsonMappers {

    private static final JsonMapper DEFAULTS = WebhookJsonMappers.create(List.of());

    private GitHubWebhookJsonMappers() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * The shared mapper; it is thread-safe and not to be reconfigured.
     *
     * @return the mapper for webhook payloads
     */
    public static JsonMapper defaults() {
        return DEFAULTS;
    }
}
