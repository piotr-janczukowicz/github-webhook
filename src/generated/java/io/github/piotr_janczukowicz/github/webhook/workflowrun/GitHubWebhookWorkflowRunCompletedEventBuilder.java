package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookWorkflow;

@Generated
public final class GitHubWebhookWorkflowRunCompletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflow workflow;
    private GitHubWebhookWorkflowRun workflowRun;

    private GitHubWebhookWorkflowRunCompletedEventBuilder() {}

    public static GitHubWebhookWorkflowRunCompletedEventBuilder builder() {
        return new GitHubWebhookWorkflowRunCompletedEventBuilder();
    }

    public static GitHubWebhookWorkflowRunCompletedEventBuilder builder(final GitHubWebhookWorkflowRunCompletedEvent from) {
        return new GitHubWebhookWorkflowRunCompletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflow(from.workflow())
                .workflowRun(from.workflowRun());
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder workflow(final GitHubWebhookWorkflow workflow) {
        this.workflow = workflow;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEventBuilder workflowRun(final GitHubWebhookWorkflowRun workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubWebhookWorkflowRunCompletedEvent build() {
        return new GitHubWebhookWorkflowRunCompletedEvent(enterprise, installation, organization, repository, sender, workflow, workflowRun);
    }
}
