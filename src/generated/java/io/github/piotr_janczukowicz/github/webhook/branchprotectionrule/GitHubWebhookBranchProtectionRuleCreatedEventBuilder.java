package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBranchProtectionRuleCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookBranchProtectionRule rule;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBranchProtectionRuleCreatedEventBuilder() {}

    public static GitHubWebhookBranchProtectionRuleCreatedEventBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleCreatedEventBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleCreatedEventBuilder builder(final GitHubWebhookBranchProtectionRuleCreatedEvent from) {
        return new GitHubWebhookBranchProtectionRuleCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .rule(from.rule())
                .sender(from.sender());
    }

    public GitHubWebhookBranchProtectionRuleCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleCreatedEventBuilder rule(final GitHubWebhookBranchProtectionRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleCreatedEvent build() {
        return new GitHubWebhookBranchProtectionRuleCreatedEvent(enterprise, installation, organization, repository, rule, sender);
    }
}
