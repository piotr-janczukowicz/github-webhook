package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookGitHubAppPermissions(
        @Nullable String issues,
        @Nullable String checks,
        @Nullable String metadata,
        @Nullable String contents,
        @Nullable String deployments,
        @JsonAnyGetter @JsonAnySetter Map<String, String> additionalProperties) {
    public GitHubWebhookGitHubAppPermissions {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
