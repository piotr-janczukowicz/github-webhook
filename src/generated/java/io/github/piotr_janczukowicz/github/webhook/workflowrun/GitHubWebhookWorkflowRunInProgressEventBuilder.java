package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookWorkflow;

@Generated
public final class GitHubWebhookWorkflowRunInProgressEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflow workflow;
    private GitHubWebhookWorkflowRunInProgressWorkflowRun workflowRun;

    private GitHubWebhookWorkflowRunInProgressEventBuilder() {}

    public static GitHubWebhookWorkflowRunInProgressEventBuilder builder() {
        return new GitHubWebhookWorkflowRunInProgressEventBuilder();
    }

    public static GitHubWebhookWorkflowRunInProgressEventBuilder builder(final GitHubWebhookWorkflowRunInProgressEvent from) {
        return new GitHubWebhookWorkflowRunInProgressEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflow(from.workflow())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder workflow(final GitHubWebhookWorkflow workflow) {
        this.workflow = workflow;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEventBuilder workflowRun(final GitHubWebhookWorkflowRunInProgressWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookWorkflowRunInProgressEvent build() {
        return new GitHubWebhookWorkflowRunInProgressEvent(enterprise, installation, organization, repository, sender, workflow, workflowRun);
    }
}
