package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryRulesetDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookRepositoryRuleset repositoryRuleset;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryRulesetDeletedEventBuilder() {}

    public static GitHubWebhookRepositoryRulesetDeletedEventBuilder builder() {
        return new GitHubWebhookRepositoryRulesetDeletedEventBuilder();
    }

    public static GitHubWebhookRepositoryRulesetDeletedEventBuilder builder(final GitHubWebhookRepositoryRulesetDeletedEvent from) {
        return new GitHubWebhookRepositoryRulesetDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .repositoryRuleset(from.repositoryRuleset())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryRulesetDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryRulesetDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryRulesetDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryRulesetDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryRulesetDeletedEventBuilder repositoryRuleset(final GitHubWebhookRepositoryRuleset repositoryRuleset) {
        this.repositoryRuleset = repositoryRuleset;
        return this;
    }

    public GitHubWebhookRepositoryRulesetDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryRulesetDeletedEvent build() {
        return new GitHubWebhookRepositoryRulesetDeletedEvent(enterprise, installation, organization, repository, repositoryRuleset, sender);
    }
}
