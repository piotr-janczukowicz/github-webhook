package io.github.piotr_janczukowicz.github.webhook.discussion;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDiscussionTransferredChanges(
        GitHubWebhookDiscussion newDiscussion, GitHubWebhookForkRepository newRepository) {
    public GitHubWebhookDiscussionTransferredChanges {
        requireNonNull(newDiscussion, "newDiscussion");
        requireNonNull(newRepository, "newRepository");
    }
}
