package io.github.piotr_janczukowicz.github.webhook.deploykey;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeployKeyCreatedKey(
        @Nullable String addedBy,

        Instant createdAt,

        long id,
        String key,
        @Nullable String lastUsed,
        boolean readOnly,
        String title,
        String url,
        boolean verified,
        @Nullable Boolean enabled) {
    public GitHubWebhookDeployKeyCreatedKey {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(key, "key");
        requireNonNull(title, "title");
        requireNonNull(url, "url");
    }
}
