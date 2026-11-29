package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookPullRequestReviewRequestRemovedEventUnknown(
        @JsonAnyGetter Map<String, Object> properties) implements GitHubWebhookPullRequestReviewRequestRemovedEvent {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookPullRequestReviewRequestRemovedEventUnknown {
        requireNonNull(properties, "properties");
        properties = MapUtils.copyWithNullValues(properties);
    }
}
