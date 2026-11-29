package io.github.piotr_janczukowicz.github.webhook.status;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookStatusCommit(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser author,
        String commentsUrl,
        GitHubWebhookStatusCommitValue commit,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser committer,
        String htmlUrl,
        String nodeId,
        List<GitHubWebhookStatusCommitParent> parents,
        String sha,
        String url) {
    public GitHubWebhookStatusCommit {
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(commit, "commit");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(parents, "parents");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
