package io.github.piotr_janczukowicz.github.webhook.ping;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookPingHookConfig(
        @Nullable GitHubWebhookPingHookConfigContentType contentType,
        @Nullable GitHubWebhookPingHookConfigInsecureSsl insecureSsl,
        @Nullable String secret,
        @Nullable String url) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitHubWebhookPingHookConfig[contentType=" + contentType + ", insecureSsl=" + insecureSsl
                + ", secret=<redacted>, url=" + url + "]";
    }
}
