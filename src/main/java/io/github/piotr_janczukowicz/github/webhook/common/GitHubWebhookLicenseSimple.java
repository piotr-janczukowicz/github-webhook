package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookLicenseSimple(
        String key,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String spdxId,
        String nodeId,
        @Nullable String htmlUrl) {
    public GitHubWebhookLicenseSimple {
        requireNonNull(key, "key");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
    }
}
