package io.github.piotr_janczukowicz.github.webhook.discussion;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionCategory;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDiscussionCategoryChangedChangesCategory(GitHubWebhookDiscussionCategory from) {
    public GitHubWebhookDiscussionCategoryChangedChangesCategory {
        requireNonNull(from, "from");
    }
}
