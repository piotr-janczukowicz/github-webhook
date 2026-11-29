package io.github.piotr_janczukowicz.github.webhook.status;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookStatusCommitParent(String htmlUrl, String sha, String url) {
    public GitHubWebhookStatusCommitParent {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
