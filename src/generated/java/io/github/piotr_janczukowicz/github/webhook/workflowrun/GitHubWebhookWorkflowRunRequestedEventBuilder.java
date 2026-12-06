package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookWorkflow;

@Generated
public final class GitHubWebhookWorkflowRunRequestedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflow workflow;
    private GitHubWebhookWorkflowRunRequestedWorkflowRun workflowRun;

    private GitHubWebhookWorkflowRunRequestedEventBuilder() {}

    public static GitHubWebhookWorkflowRunRequestedEventBuilder builder() {
        return new GitHubWebhookWorkflowRunRequestedEventBuilder();
    }

    public static GitHubWebhookWorkflowRunRequestedEventBuilder builder(final GitHubWebhookWorkflowRunRequestedEvent from) {
        return new GitHubWebhookWorkflowRunRequestedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflow(from.workflow())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder workflow(final GitHubWebhookWorkflow workflow) {
        this.workflow = workflow;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEventBuilder workflowRun(final GitHubWebhookWorkflowRunRequestedWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookWorkflowRunRequestedEvent build() {
        return new GitHubWebhookWorkflowRunRequestedEvent(enterprise, installation, organization, repository, sender, workflow, workflowRun);
    }
}
