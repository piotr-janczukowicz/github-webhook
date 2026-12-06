package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeployment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookWorkflowJobInProgressEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflowJobInProgressWorkflowJob workflowJob;
    private GitHubWebhookDeployment deployment;

    private GitHubWebhookWorkflowJobInProgressEventBuilder() {}

    public static GitHubWebhookWorkflowJobInProgressEventBuilder builder() {
        return new GitHubWebhookWorkflowJobInProgressEventBuilder();
    }

    public static GitHubWebhookWorkflowJobInProgressEventBuilder builder(final GitHubWebhookWorkflowJobInProgressEvent from) {
        return new GitHubWebhookWorkflowJobInProgressEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflowJob(from.workflowJob())
                .deployment(from.deployment());
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder workflowJob(final GitHubWebhookWorkflowJobInProgressWorkflowJob workflowJob) {
        this.workflowJob = workflowJob;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookWorkflowJobInProgressEvent build() {
        return new GitHubWebhookWorkflowJobInProgressEvent(enterprise, installation, organization, repository, sender, workflowJob, deployment);
    }
}
