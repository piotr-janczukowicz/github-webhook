package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryRulesetEditedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookRepositoryRuleset repositoryRuleset;
    private GitHubWebhookRepositoryRulesetEditedChanges changes;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryRulesetEditedEventBuilder() {}

    public static GitHubWebhookRepositoryRulesetEditedEventBuilder builder() {
        return new GitHubWebhookRepositoryRulesetEditedEventBuilder();
    }

    public static GitHubWebhookRepositoryRulesetEditedEventBuilder builder(final GitHubWebhookRepositoryRulesetEditedEvent from) {
        return new GitHubWebhookRepositoryRulesetEditedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .repositoryRuleset(from.repositoryRuleset())
                .changes(from.changes())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder repositoryRuleset(final GitHubWebhookRepositoryRuleset repositoryRuleset) {
        this.repositoryRuleset = repositoryRuleset;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder changes(final GitHubWebhookRepositoryRulesetEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryRulesetEditedEvent build() {
        return new GitHubWebhookRepositoryRulesetEditedEvent(enterprise, installation, organization, repository, repositoryRuleset, changes, sender);
    }
}
