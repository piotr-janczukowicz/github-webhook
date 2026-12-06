package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookRequiredReviewerConfiguration(
        List<String> filePatterns, int minimumApprovals, GitHubWebhookReviewer reviewer) {
    public GitHubWebhookRequiredReviewerConfiguration {
        requireNonNull(filePatterns, "filePatterns");
        requireNonNull(reviewer, "reviewer");
    }
}
