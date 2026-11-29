package io.github.piotr_janczukowicz.github.webhook.meta;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMetaDeletedHookConfig(
        GitHubWebhookMetaDeletedHookConfigContentType contentType,
        String insecureSsl,
        @Nullable String secret,
        String url) {
    public GitHubWebhookMetaDeletedHookConfig {
        requireNonNull(contentType, "contentType");
        requireNonNull(insecureSsl, "insecureSsl");
        requireNonNull(url, "url");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitHubWebhookMetaDeletedHookConfig[contentType=" + contentType + ", insecureSsl=" + insecureSsl
                + ", secret=<redacted>, url=" + url + "]";
    }
}
