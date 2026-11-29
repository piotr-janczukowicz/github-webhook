package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        int number,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookPullRequestReviewRequestedRequestedReviewerPullRequest pullRequest,
        GitHubWebhookForkRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee requestedReviewer,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookPullRequestReviewRequestedEvent {
    public GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent {
        requireNonNull(pullRequest, "pullRequest");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
    }
}
