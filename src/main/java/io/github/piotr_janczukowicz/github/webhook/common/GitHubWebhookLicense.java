package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookLicense(
        String key,
        String name,
        String nodeId,
        String spdxId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url) {
    public GitHubWebhookLicense {
        requireNonNull(key, "key");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(spdxId, "spdxId");
    }
}
