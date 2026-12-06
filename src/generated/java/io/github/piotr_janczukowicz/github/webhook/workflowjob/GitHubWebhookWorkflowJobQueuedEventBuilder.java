package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeployment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookWorkflowJobQueuedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflowJobQueuedWorkflowJob workflowJob;
    private GitHubWebhookDeployment deployment;

    private GitHubWebhookWorkflowJobQueuedEventBuilder() {}

    public static GitHubWebhookWorkflowJobQueuedEventBuilder builder() {
        return new GitHubWebhookWorkflowJobQueuedEventBuilder();
    }

    public static GitHubWebhookWorkflowJobQueuedEventBuilder builder(final GitHubWebhookWorkflowJobQueuedEvent from) {
        return new GitHubWebhookWorkflowJobQueuedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflowJob(from.workflowJob())
                .deployment(from.deployment());
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder workflowJob(final GitHubWebhookWorkflowJobQueuedWorkflowJob workflowJob) {
        this.workflowJob = workflowJob;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookWorkflowJobQueuedEvent build() {
        return new GitHubWebhookWorkflowJobQueuedEvent(enterprise, installation, organization, repository, sender, workflowJob, deployment);
    }
}
