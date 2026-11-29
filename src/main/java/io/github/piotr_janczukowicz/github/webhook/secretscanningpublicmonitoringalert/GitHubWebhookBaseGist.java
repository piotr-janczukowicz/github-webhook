package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookBaseGist(
        String url,
        String forksUrl,
        String commitsUrl,
        String id,
        String nodeId,
        String gitPullUrl,
        String gitPushUrl,
        String htmlUrl,
        Map<String, GitHubWebhookBaseGistFiles> files,
        @JsonProperty("public") boolean publicValue,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        int comments,
        @Nullable Boolean commentsEnabled,
        String commentsUrl,
        @Nullable GitHubWebhookSimpleUser owner,
        @Nullable Boolean truncated) {
    public GitHubWebhookBaseGist {
        requireNonNull(url, "url");
        requireNonNull(forksUrl, "forksUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(id, "id");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(gitPullUrl, "gitPullUrl");
        requireNonNull(gitPushUrl, "gitPushUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(files, "files");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(commentsUrl, "commentsUrl");
    }
}
