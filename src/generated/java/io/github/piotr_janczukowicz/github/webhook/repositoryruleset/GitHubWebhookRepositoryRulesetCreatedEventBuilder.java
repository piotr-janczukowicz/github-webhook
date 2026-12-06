package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryRulesetCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookRepositoryRuleset repositoryRuleset;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryRulesetCreatedEventBuilder() {}

    public static GitHubWebhookRepositoryRulesetCreatedEventBuilder builder() {
        return new GitHubWebhookRepositoryRulesetCreatedEventBuilder();
    }

    public static GitHubWebhookRepositoryRulesetCreatedEventBuilder builder(final GitHubWebhookRepositoryRulesetCreatedEvent from) {
        return new GitHubWebhookRepositoryRulesetCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .repositoryRuleset(from.repositoryRuleset())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryRulesetCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryRulesetCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryRulesetCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryRulesetCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryRulesetCreatedEventBuilder repositoryRuleset(final GitHubWebhookRepositoryRuleset repositoryRuleset) {
        this.repositoryRuleset = repositoryRuleset;
        return this;
    }

    public GitHubWebhookRepositoryRulesetCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryRulesetCreatedEvent build() {
        return new GitHubWebhookRepositoryRulesetCreatedEvent(enterprise, installation, organization, repository, repositoryRuleset, sender);
    }
}
