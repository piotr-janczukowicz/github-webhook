package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMergeMergeMethod;
import java.util.List;

@Generated
public final class GitHubWebhookPullRequestParametersBuilder {

    private List<GitHubWebhookPullRequestAutoMergeMergeMethod> allowedMergeMethods;
    private boolean dismissStaleReviewsOnPush;
    private GitHubWebhookDismissalRestriction dismissalRestriction;
    private boolean requireCodeOwnerReview;
    private Boolean requireExtraApprovalForUnattributedChanges;
    private boolean requireLastPushApproval;
    private int requiredApprovingReviewCount;
    private boolean requiredReviewThreadResolution;
    private List<GitHubWebhookRequiredReviewerConfiguration> requiredReviewers;

    private GitHubWebhookPullRequestParametersBuilder() {}

    public static GitHubWebhookPullRequestParametersBuilder builder() {
        return new GitHubWebhookPullRequestParametersBuilder();
    }

    public static GitHubWebhookPullRequestParametersBuilder builder(final GitHubWebhookPullRequestParameters from) {
        return new GitHubWebhookPullRequestParametersBuilder()
                .allowedMergeMethods(from.allowedMergeMethods())
                .dismissStaleReviewsOnPush(from.dismissStaleReviewsOnPush())
                .dismissalRestriction(from.dismissalRestriction())
                .requireCodeOwnerReview(from.requireCodeOwnerReview())
                .requireExtraApprovalForUnattributedChanges(from.requireExtraApprovalForUnattributedChanges())
                .requireLastPushApproval(from.requireLastPushApproval())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requiredReviewThreadResolution(from.requiredReviewThreadResolution())
                .requiredReviewers(from.requiredReviewers());
    }

    public GitHubWebhookPullRequestParametersBuilder allowedMergeMethods(final List<GitHubWebhookPullRequestAutoMergeMergeMethod> allowedMergeMethods) {
        this.allowedMergeMethods = allowedMergeMethods;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder dismissStaleReviewsOnPush(final boolean dismissStaleReviewsOnPush) {
        this.dismissStaleReviewsOnPush = dismissStaleReviewsOnPush;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder dismissalRestriction(final GitHubWebhookDismissalRestriction dismissalRestriction) {
        this.dismissalRestriction = dismissalRestriction;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder requireCodeOwnerReview(final boolean requireCodeOwnerReview) {
        this.requireCodeOwnerReview = requireCodeOwnerReview;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder requireExtraApprovalForUnattributedChanges(final Boolean requireExtraApprovalForUnattributedChanges) {
        this.requireExtraApprovalForUnattributedChanges = requireExtraApprovalForUnattributedChanges;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder requireLastPushApproval(final boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder requiredApprovingReviewCount(final int requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder requiredReviewThreadResolution(final boolean requiredReviewThreadResolution) {
        this.requiredReviewThreadResolution = requiredReviewThreadResolution;
        return this;
    }

    public GitHubWebhookPullRequestParametersBuilder requiredReviewers(final List<GitHubWebhookRequiredReviewerConfiguration> requiredReviewers) {
        this.requiredReviewers = requiredReviewers;
        return this;
    }

    public GitHubWebhookPullRequestParameters build() {
        return new GitHubWebhookPullRequestParameters(allowedMergeMethods, dismissStaleReviewsOnPush, dismissalRestriction, requireCodeOwnerReview, requireExtraApprovalForUnattributedChanges, requireLastPushApproval, requiredApprovingReviewCount, requiredReviewThreadResolution, requiredReviewers);
    }
}
