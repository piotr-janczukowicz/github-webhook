package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRequiredReviewerConfigurationBuilder {

    private List<String> filePatterns;
    private int minimumApprovals;
    private GitHubWebhookReviewer reviewer;

    private GitHubWebhookRequiredReviewerConfigurationBuilder() {}

    public static GitHubWebhookRequiredReviewerConfigurationBuilder builder() {
        return new GitHubWebhookRequiredReviewerConfigurationBuilder();
    }

    public static GitHubWebhookRequiredReviewerConfigurationBuilder builder(final GitHubWebhookRequiredReviewerConfiguration from) {
        return new GitHubWebhookRequiredReviewerConfigurationBuilder()
                .filePatterns(from.filePatterns())
                .minimumApprovals(from.minimumApprovals())
                .reviewer(from.reviewer());
    }

    public GitHubWebhookRequiredReviewerConfigurationBuilder filePatterns(final List<String> filePatterns) {
        this.filePatterns = filePatterns;
        return this;
    }

    public GitHubWebhookRequiredReviewerConfigurationBuilder minimumApprovals(final int minimumApprovals) {
        this.minimumApprovals = minimumApprovals;
        return this;
    }

    public GitHubWebhookRequiredReviewerConfigurationBuilder reviewer(final GitHubWebhookReviewer reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubWebhookRequiredReviewerConfiguration build() {
        return new GitHubWebhookRequiredReviewerConfiguration(filePatterns, minimumApprovals, reviewer);
    }
}
