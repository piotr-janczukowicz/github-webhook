package io.github.piotr_janczukowicz.github.webhook.workflowdispatch;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.Map;

@Generated
public final class GitHubWebhookWorkflowDispatchEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private Map<String, Object> inputs;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private String workflow;

    private GitHubWebhookWorkflowDispatchEventBuilder() {}

    public static GitHubWebhookWorkflowDispatchEventBuilder builder() {
        return new GitHubWebhookWorkflowDispatchEventBuilder();
    }

    public static GitHubWebhookWorkflowDispatchEventBuilder builder(final GitHubWebhookWorkflowDispatchEvent from) {
        return new GitHubWebhookWorkflowDispatchEventBuilder()
                .enterprise(from.enterprise())
                .inputs(from.inputs())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender())
                .workflow(from.workflow());
    }

    public GitHubWebhookWorkflowDispatchEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder inputs(final Map<String, Object> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEventBuilder workflow(final String workflow) {
        this.workflow = workflow;
        return this;
    }

    public GitHubWebhookWorkflowDispatchEvent build() {
        return new GitHubWebhookWorkflowDispatchEvent(enterprise, inputs, installation, organization, ref, repository, sender, workflow);
    }
}
