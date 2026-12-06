package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder() {}

    public static GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder builder() {
        return new GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder();
    }

    public static GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder builder(final GitHubWebhookBranchProtectionConfigurationDisabledEvent from) {
        return new GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationDisabledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationDisabledEvent build() {
        return new GitHubWebhookBranchProtectionConfigurationDisabledEvent(enterprise, installation, organization, repository, sender);
    }
}
