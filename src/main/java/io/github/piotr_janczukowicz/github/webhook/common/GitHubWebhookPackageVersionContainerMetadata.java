package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackageVersionContainerMetadata(
        @Nullable Map<String, Object> labels,

        @Nullable Map<String, Object> manifest,

        @Nullable GitHubWebhookPackageVersionContainerMetadataTag tag) {}
