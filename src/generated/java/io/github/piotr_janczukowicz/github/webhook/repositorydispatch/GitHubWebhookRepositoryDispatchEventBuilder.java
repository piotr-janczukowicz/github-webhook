package io.github.piotr_janczukowicz.github.webhook.repositorydispatch;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.Map;

@Generated
public final class GitHubWebhookRepositoryDispatchEventBuilder {

    private String action;
    private String branch;
    private Map<String, Object> clientPayload;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryDispatchEventBuilder() {}

    public static GitHubWebhookRepositoryDispatchEventBuilder builder() {
        return new GitHubWebhookRepositoryDispatchEventBuilder();
    }

    public static GitHubWebhookRepositoryDispatchEventBuilder builder(final GitHubWebhookRepositoryDispatchEvent from) {
        return new GitHubWebhookRepositoryDispatchEventBuilder()
                .action(from.action())
                .branch(from.branch())
                .clientPayload(from.clientPayload())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryDispatchEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder clientPayload(final Map<String, Object> clientPayload) {
        this.clientPayload = clientPayload;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryDispatchEvent build() {
        return new GitHubWebhookRepositoryDispatchEvent(action, branch, clientPayload, enterprise, installation, organization, repository, sender);
    }
}
