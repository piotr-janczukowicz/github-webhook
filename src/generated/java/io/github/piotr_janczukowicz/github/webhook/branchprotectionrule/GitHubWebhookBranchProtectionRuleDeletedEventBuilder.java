package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBranchProtectionRuleDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookBranchProtectionRule rule;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBranchProtectionRuleDeletedEventBuilder() {}

    public static GitHubWebhookBranchProtectionRuleDeletedEventBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleDeletedEventBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleDeletedEventBuilder builder(final GitHubWebhookBranchProtectionRuleDeletedEvent from) {
        return new GitHubWebhookBranchProtectionRuleDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .rule(from.rule())
                .sender(from.sender());
    }

    public GitHubWebhookBranchProtectionRuleDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleDeletedEventBuilder rule(final GitHubWebhookBranchProtectionRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleDeletedEvent build() {
        return new GitHubWebhookBranchProtectionRuleDeletedEvent(enterprise, installation, organization, repository, rule, sender);
    }
}
