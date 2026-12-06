package io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookBranchProtectionRuleEditedEventBuilder {

    private GitHubWebhookBranchProtectionRuleEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookBranchProtectionRule rule;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookBranchProtectionRuleEditedEventBuilder() {}

    public static GitHubWebhookBranchProtectionRuleEditedEventBuilder builder() {
        return new GitHubWebhookBranchProtectionRuleEditedEventBuilder();
    }

    public static GitHubWebhookBranchProtectionRuleEditedEventBuilder builder(final GitHubWebhookBranchProtectionRuleEditedEvent from) {
        return new GitHubWebhookBranchProtectionRuleEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .rule(from.rule())
                .sender(from.sender());
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder changes(final GitHubWebhookBranchProtectionRuleEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder rule(final GitHubWebhookBranchProtectionRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookBranchProtectionRuleEditedEvent build() {
        return new GitHubWebhookBranchProtectionRuleEditedEvent(changes, enterprise, installation, organization, repository, rule, sender);
    }
}
