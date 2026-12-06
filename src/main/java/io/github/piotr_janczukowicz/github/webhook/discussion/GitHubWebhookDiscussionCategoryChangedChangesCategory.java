package io.github.piotr_janczukowicz.github.webhook.discussion;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionCategory;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookDiscussionCategoryChangedChangesCategory(GitHubWebhookDiscussionCategory from) {
    public GitHubWebhookDiscussionCategoryChangedChangesCategory {
        requireNonNull(from, "from");
    }
}
