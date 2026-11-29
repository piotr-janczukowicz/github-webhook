package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookWorkflow;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentStatusCreatedEvent(
        @Nullable GitHubWebhookDeploymentStatusCreatedCheckRun checkRun,
        GitHubWebhookDeployment deployment,
        GitHubWebhookDeploymentStatusCreatedDeploymentStatus deploymentStatus,
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender,
        @Nullable GitHubWebhookWorkflow workflow,
        @Nullable GitHubWebhookDeploymentWorkflowRun workflowRun)
        implements GitHubWebhookDeploymentStatusEvent {
    public GitHubWebhookDeploymentStatusCreatedEvent {
        requireNonNull(deployment, "deployment");
        requireNonNull(deploymentStatus, "deploymentStatus");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
    }
}
