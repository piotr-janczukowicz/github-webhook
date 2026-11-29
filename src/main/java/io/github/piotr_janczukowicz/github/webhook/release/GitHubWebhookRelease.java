package io.github.piotr_janczukowicz.github.webhook.release;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRelease(
        List<@Nullable GitHubWebhookReleaseAsset> assets,
        String assetsUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        @Nullable String discussionUrl,
        boolean draft,
        String htmlUrl,
        long id,
        boolean immutable,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        String nodeId,
        boolean prerelease,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant publishedAt,
        @Nullable GitHubWebhookReactions reactions,
        String tagName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String tarballUrl,
        String targetCommitish,
        String uploadUrl,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String zipballUrl) {
    public GitHubWebhookRelease {
        requireNonNull(assets, "assets");
        requireNonNull(assetsUrl, "assetsUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(tagName, "tagName");
        requireNonNull(targetCommitish, "targetCommitish");
        requireNonNull(uploadUrl, "uploadUrl");
        requireNonNull(url, "url");
    }
}
