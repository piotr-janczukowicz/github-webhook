package io.github.piotr_janczukowicz.github.webhook.checkrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCodeOfConduct(
        String key,
        String name,
        String url,
        @Nullable String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl) {
    public GitHubWebhookCodeOfConduct {
        requireNonNull(key, "key");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }
}
