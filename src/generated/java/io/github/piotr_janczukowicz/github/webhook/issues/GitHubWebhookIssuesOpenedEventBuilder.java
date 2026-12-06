package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesOpenedEventBuilder {

    private GitHubWebhookIssuesOpenedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssuesOpenedIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesOpenedEventBuilder() {}

    public static GitHubWebhookIssuesOpenedEventBuilder builder() {
        return new GitHubWebhookIssuesOpenedEventBuilder();
    }

    public static GitHubWebhookIssuesOpenedEventBuilder builder(final GitHubWebhookIssuesOpenedEvent from) {
        return new GitHubWebhookIssuesOpenedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesOpenedEventBuilder changes(final GitHubWebhookIssuesOpenedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookIssuesOpenedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesOpenedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesOpenedEventBuilder issue(final GitHubWebhookIssuesOpenedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesOpenedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesOpenedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesOpenedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesOpenedEvent build() {
        return new GitHubWebhookIssuesOpenedEvent(changes, enterprise, installation, issue, organization, repository, sender);
    }
}
