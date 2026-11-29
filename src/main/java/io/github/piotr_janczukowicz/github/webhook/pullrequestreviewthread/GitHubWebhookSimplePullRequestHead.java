package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSimplePullRequestHead(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String label,
        String ref,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookRepository repo,
        String sha,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookSimplePullRequestHead {
        requireNonNull(ref, "ref");
        requireNonNull(sha, "sha");
    }
}
