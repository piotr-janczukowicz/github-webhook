package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookReactions(
        @JsonProperty("+1") int plusOne,
        @JsonProperty("-1") int minusOne,
        int confused,
        int eyes,
        int heart,
        int hooray,
        int laugh,
        int rocket,
        int totalCount,
        String url) {
    public GitHubWebhookReactions {
        requireNonNull(url, "url");
    }
}
