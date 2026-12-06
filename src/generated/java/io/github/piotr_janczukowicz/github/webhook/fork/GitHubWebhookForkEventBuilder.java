package io.github.piotr_janczukowicz.github.webhook.fork;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookForkEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookRepository forkee;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookForkEventBuilder() {}

    public static GitHubWebhookForkEventBuilder builder() {
        return new GitHubWebhookForkEventBuilder();
    }

    public static GitHubWebhookForkEventBuilder builder(final GitHubWebhookForkEvent from) {
        return new GitHubWebhookForkEventBuilder()
                .enterprise(from.enterprise())
                .forkee(from.forkee())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookForkEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookForkEventBuilder forkee(final GitHubWebhookRepository forkee) {
        this.forkee = forkee;
        return this;
    }

    public GitHubWebhookForkEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookForkEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookForkEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookForkEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookForkEvent build() {
        return new GitHubWebhookForkEvent(enterprise, forkee, installation, organization, repository, sender);
    }
}
