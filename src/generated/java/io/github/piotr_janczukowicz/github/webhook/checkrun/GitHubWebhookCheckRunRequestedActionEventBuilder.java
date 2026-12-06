package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCheckRunRequestedActionEventBuilder {

    private GitHubWebhookCheckRun checkRun;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookCheckRunRequestedActionValue requestedAction;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCheckRunRequestedActionEventBuilder() {}

    public static GitHubWebhookCheckRunRequestedActionEventBuilder builder() {
        return new GitHubWebhookCheckRunRequestedActionEventBuilder();
    }

    public static GitHubWebhookCheckRunRequestedActionEventBuilder builder(final GitHubWebhookCheckRunRequestedActionEvent from) {
        return new GitHubWebhookCheckRunRequestedActionEventBuilder()
                .checkRun(from.checkRun())
                .installation(from.installation())
                .enterprise(from.enterprise())
                .organization(from.organization())
                .repository(from.repository())
                .requestedAction(from.requestedAction())
                .sender(from.sender());
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder checkRun(final GitHubWebhookCheckRun checkRun) {
        this.checkRun = checkRun;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder requestedAction(final GitHubWebhookCheckRunRequestedActionValue requestedAction) {
        this.requestedAction = requestedAction;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCheckRunRequestedActionEvent build() {
        return new GitHubWebhookCheckRunRequestedActionEvent(checkRun, installation, enterprise, organization, repository, requestedAction, sender);
    }
}
