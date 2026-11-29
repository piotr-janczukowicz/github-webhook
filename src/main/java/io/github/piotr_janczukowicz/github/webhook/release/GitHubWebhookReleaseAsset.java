package io.github.piotr_janczukowicz.github.webhook.release;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookReleaseAsset(
        String browserDownloadUrl,
        String contentType,
        Instant createdAt,
        long downloadCount,
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String label,
        String name,
        String nodeId,
        long size,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String digest,
        GitHubWebhookReleaseAssetState state,
        Instant updatedAt,
        @Nullable GitHubWebhookUserWithoutViewType uploader,
        String url) {
    public GitHubWebhookReleaseAsset {
        requireNonNull(browserDownloadUrl, "browserDownloadUrl");
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
