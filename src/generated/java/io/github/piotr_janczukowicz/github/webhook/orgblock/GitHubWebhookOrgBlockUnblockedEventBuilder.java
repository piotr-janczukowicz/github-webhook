package io.github.piotr_janczukowicz.github.webhook.orgblock;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookOrgBlockUnblockedEventBuilder {

    private GitHubWebhookUser blockedUser;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrgBlockUnblockedEventBuilder() {}

    public static GitHubWebhookOrgBlockUnblockedEventBuilder builder() {
        return new GitHubWebhookOrgBlockUnblockedEventBuilder();
    }

    public static GitHubWebhookOrgBlockUnblockedEventBuilder builder(final GitHubWebhookOrgBlockUnblockedEvent from) {
        return new GitHubWebhookOrgBlockUnblockedEventBuilder()
                .blockedUser(from.blockedUser())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookOrgBlockUnblockedEventBuilder blockedUser(final GitHubWebhookUser blockedUser) {
        this.blockedUser = blockedUser;
        return this;
    }

    public GitHubWebhookOrgBlockUnblockedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrgBlockUnblockedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrgBlockUnblockedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrgBlockUnblockedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookOrgBlockUnblockedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrgBlockUnblockedEvent build() {
        return new GitHubWebhookOrgBlockUnblockedEvent(blockedUser, enterprise, installation, organization, repository, sender);
    }
}
