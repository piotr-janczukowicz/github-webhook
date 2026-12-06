package io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder() {}

    public static GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder builder() {
        return new GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder();
    }

    public static GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder builder(final GitHubWebhookBranchProtectionConfigurationEnabledEvent from) {
        return new GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationEnabledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBranchProtectionConfigurationEnabledEvent build() {
        return new GitHubWebhookBranchProtectionConfigurationEnabledEvent(enterprise, installation, organization, repository, sender);
    }
}
