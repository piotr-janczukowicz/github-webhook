package io.github.piotr_janczukowicz.github.webhook.discussion;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDiscussionUnansweredEvent(
        GitHubWebhookDiscussion discussion,
        GitHubWebhookDiscussionAnsweredAnswer oldAnswer,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        @Nullable GitHubWebhookSimpleUser sender)
        implements GitHubWebhookDiscussionEvent {
    public GitHubWebhookDiscussionUnansweredEvent {
        requireNonNull(discussion, "discussion");
        requireNonNull(oldAnswer, "oldAnswer");
        requireNonNull(repository, "repository");
    }
}
