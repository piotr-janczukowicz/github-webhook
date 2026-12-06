package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookWorkflow;

@Generated
public final class GitHubWebhookDeploymentStatusCreatedEventBuilder {

    private GitHubWebhookDeploymentStatusCreatedCheckRun checkRun;
    private GitHubWebhookDeployment deployment;
    private GitHubWebhookDeploymentStatusCreatedDeploymentStatus deploymentStatus;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflow workflow;
    private GitHubWebhookDeploymentWorkflowRun workflowRun;

    private GitHubWebhookDeploymentStatusCreatedEventBuilder() {}

    public static GitHubWebhookDeploymentStatusCreatedEventBuilder builder() {
        return new GitHubWebhookDeploymentStatusCreatedEventBuilder();
    }

    public static GitHubWebhookDeploymentStatusCreatedEventBuilder builder(final GitHubWebhookDeploymentStatusCreatedEvent from) {
        return new GitHubWebhookDeploymentStatusCreatedEventBuilder()
                .checkRun(from.checkRun())
                .deployment(from.deployment())
                .deploymentStatus(from.deploymentStatus())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflow(from.workflow())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder checkRun(final GitHubWebhookDeploymentStatusCreatedCheckRun checkRun) {
        this.checkRun = checkRun;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder deploymentStatus(final GitHubWebhookDeploymentStatusCreatedDeploymentStatus deploymentStatus) {
        this.deploymentStatus = deploymentStatus;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder workflow(final GitHubWebhookWorkflow workflow) {
        this.workflow = workflow;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEventBuilder workflowRun(final GitHubWebhookDeploymentWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedEvent build() {
        return new GitHubWebhookDeploymentStatusCreatedEvent(checkRun, deployment, deploymentStatus, enterprise, installation, organization, repository, sender, workflow, workflowRun);
    }
}
