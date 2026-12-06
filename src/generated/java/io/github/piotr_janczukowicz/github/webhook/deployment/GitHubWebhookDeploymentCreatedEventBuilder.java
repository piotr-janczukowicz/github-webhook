package io.github.piotr_janczukowicz.github.webhook.deployment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookWorkflow;

@Generated
public final class GitHubWebhookDeploymentCreatedEventBuilder {

    private GitHubWebhookDeployment deployment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflow workflow;
    private GitHubWebhookDeploymentWorkflowRun workflowRun;

    private GitHubWebhookDeploymentCreatedEventBuilder() {}

    public static GitHubWebhookDeploymentCreatedEventBuilder builder() {
        return new GitHubWebhookDeploymentCreatedEventBuilder();
    }

    public static GitHubWebhookDeploymentCreatedEventBuilder builder(final GitHubWebhookDeploymentCreatedEvent from) {
        return new GitHubWebhookDeploymentCreatedEventBuilder()
                .deployment(from.deployment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflow(from.workflow())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookDeploymentCreatedEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder workflow(final GitHubWebhookWorkflow workflow) {
        this.workflow = workflow;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEventBuilder workflowRun(final GitHubWebhookDeploymentWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookDeploymentCreatedEvent build() {
        return new GitHubWebhookDeploymentCreatedEvent(deployment, enterprise, installation, organization, repository, sender, workflow, workflowRun);
    }
}
