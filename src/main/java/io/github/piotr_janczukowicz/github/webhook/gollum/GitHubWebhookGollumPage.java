package io.github.piotr_janczukowicz.github.webhook.gollum;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookGollumPage(
        GitHubWebhookGollumPageAction action,
        String htmlUrl,
        String pageName,
        String sha,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String summary,
        String title) {
    public GitHubWebhookGollumPage {
        requireNonNull(action, "action");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(pageName, "pageName");
        requireNonNull(sha, "sha");
        requireNonNull(title, "title");
    }
}
