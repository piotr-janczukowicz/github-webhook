package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentReviewRequestedEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        String environment,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser requestor,
        List<GitHubWebhookDeploymentReviewRequestedReviewer> reviewers,
        GitHubWebhookSimpleUser sender,
        String since,
        GitHubWebhookDeploymentReviewRequestedWorkflowJobRun workflowJobRun,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDeploymentWorkflowRun workflowRun)
        implements GitHubWebhookDeploymentReviewEvent {
    public GitHubWebhookDeploymentReviewRequestedEvent {
        requireNonNull(environment, "environment");
        requireNonNull(organization, "organization");
        requireNonNull(repository, "repository");
        requireNonNull(reviewers, "reviewers");
        requireNonNull(sender, "sender");
        requireNonNull(since, "since");
        requireNonNull(workflowJobRun, "workflowJobRun");
    }
}
