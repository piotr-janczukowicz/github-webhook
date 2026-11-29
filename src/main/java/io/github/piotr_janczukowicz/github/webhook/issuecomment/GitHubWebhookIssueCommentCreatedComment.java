package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookGitHubApp;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMinimizedIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPinnedIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssueCommentCreatedComment(
        GitHubWebhookIssueAuthorAssociation authorAssociation,
        String body,
        Instant createdAt,
        String htmlUrl,
        long id,
        String issueUrl,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookGitHubApp performedViaGithubApp,
        GitHubWebhookReactions reactions,
        Instant updatedAt,
        String url,
        @Nullable GitHubWebhookPinnedIssueComment pin,
        @Nullable GitHubWebhookMinimizedIssueComment minimized,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookIssueCommentCreatedComment {
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(body, "body");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(issueUrl, "issueUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(reactions, "reactions");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
