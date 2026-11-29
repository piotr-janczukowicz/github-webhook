package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRubyGemsMetadata(
        @Nullable String name,
        @Nullable String description,
        @Nullable String readme,
        @Nullable String homepage,
        @Nullable GitHubWebhookRubyGemsMetadataVersionInfo versionInfo,
        @Nullable String platform,
        @Nullable Map<String, String> metadata,
        @Nullable String repo,
        @Nullable List<Map<String, String>> dependencies,
        @Nullable String commitOid) {}
