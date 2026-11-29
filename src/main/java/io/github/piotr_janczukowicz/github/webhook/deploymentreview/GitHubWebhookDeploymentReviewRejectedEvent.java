package io.github.piotr_janczukowicz.github.webhook.deploymentreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentReviewRejectedEvent(
        @Nullable GitHubWebhookDeploymentReviewApprovedApprover approver,
        @Nullable String comment,
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        @Nullable List<GitHubWebhookDeploymentReviewApprovedReviewer> reviewers,
        GitHubWebhookSimpleUser sender,
        String since,
        @Nullable GitHubWebhookDeploymentReviewApprovedWorkflowJobRun workflowJobRun,
        @Nullable List<GitHubWebhookDeploymentReviewRejectedWorkflowJobRun> workflowJobRuns,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDeploymentReviewRejectedWorkflowRun workflowRun)
        implements GitHubWebhookDeploymentReviewEvent {
    public GitHubWebhookDeploymentReviewRejectedEvent {
        requireNonNull(organization, "organization");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
        requireNonNull(since, "since");
    }
}
