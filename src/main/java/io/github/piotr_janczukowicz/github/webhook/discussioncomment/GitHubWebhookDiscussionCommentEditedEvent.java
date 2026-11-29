package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDiscussionCommentEditedEvent(
        GitHubWebhookDiscussionCommentEditedChanges changes,
        GitHubWebhookDiscussionCommentEditedComment comment,
        GitHubWebhookDiscussion discussion,
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookDiscussionCommentEvent {
    public GitHubWebhookDiscussionCommentEditedEvent {
        requireNonNull(changes, "changes");
        requireNonNull(comment, "comment");
        requireNonNull(discussion, "discussion");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
    }
}
