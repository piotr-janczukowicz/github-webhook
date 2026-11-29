package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCommitCommentCreatedComment(
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        String body,
        String commitId,

        Instant createdAt,

        String htmlUrl,
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer line,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String path,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer position,
        @Nullable GitHubWebhookReactions reactions,

        Instant updatedAt,

        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookCommitCommentCreatedComment {
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(body, "body");
        requireNonNull(commitId, "commitId");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
