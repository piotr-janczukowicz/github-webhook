package io.github.piotr_janczukowicz.github.webhook.pagebuild;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPageBuildEventBuilder {

    private GitHubWebhookPageBuildValue buildValue;
    private GitHubWebhookEnterprise enterprise;
    private long id;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPageBuildEventBuilder() {}

    public static GitHubWebhookPageBuildEventBuilder builder() {
        return new GitHubWebhookPageBuildEventBuilder();
    }

    public static GitHubWebhookPageBuildEventBuilder builder(final GitHubWebhookPageBuildEvent from) {
        return new GitHubWebhookPageBuildEventBuilder()
                .buildValue(from.buildValue())
                .enterprise(from.enterprise())
                .id(from.id())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPageBuildEventBuilder buildValue(final GitHubWebhookPageBuildValue buildValue) {
        this.buildValue = buildValue;
        return this;
    }

    public GitHubWebhookPageBuildEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPageBuildEventBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPageBuildEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPageBuildEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPageBuildEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPageBuildEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPageBuildEvent build() {
        return new GitHubWebhookPageBuildEvent(buildValue, enterprise, id, installation, organization, repository, sender);
    }
}
