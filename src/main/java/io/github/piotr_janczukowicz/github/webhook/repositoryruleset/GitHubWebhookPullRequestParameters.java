package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestParameters(
        @Nullable List<GitHubWebhookPullRequestAutoMergeMergeMethod> allowedMergeMethods,
        boolean dismissStaleReviewsOnPush,
        @Nullable GitHubWebhookDismissalRestriction dismissalRestriction,
        boolean requireCodeOwnerReview,
        @Nullable Boolean requireExtraApprovalForUnattributedChanges,
        boolean requireLastPushApproval,
        int requiredApprovingReviewCount,
        boolean requiredReviewThreadResolution,
        @Nullable List<GitHubWebhookRequiredReviewerConfiguration> requiredReviewers) {}
