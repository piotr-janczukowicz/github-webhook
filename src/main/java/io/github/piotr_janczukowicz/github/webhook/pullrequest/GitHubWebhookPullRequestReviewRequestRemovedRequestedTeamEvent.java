package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        int number,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamPullRequest pullRequest,
        GitHubWebhookForkRepository repository,
        GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam requestedTeam,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookPullRequestReviewRequestRemovedEvent {
    public GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent {
        requireNonNull(pullRequest, "pullRequest");
        requireNonNull(repository, "repository");
        requireNonNull(requestedTeam, "requestedTeam");
        requireNonNull(sender, "sender");
    }
}
