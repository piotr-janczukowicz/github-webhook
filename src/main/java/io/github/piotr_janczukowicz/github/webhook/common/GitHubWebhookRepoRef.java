package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRepoRef(long id, String url, String name) {
    public GitHubWebhookRepoRef {
        requireNonNull(url, "url");
        requireNonNull(name, "name");
    }
}
