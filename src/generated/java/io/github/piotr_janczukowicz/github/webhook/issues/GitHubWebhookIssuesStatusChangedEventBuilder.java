package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesStatusChangedEventBuilder {

    private GitHubWebhookIssuesStatusChangedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookIssueStatus status;

    private GitHubWebhookIssuesStatusChangedEventBuilder() {}

    public static GitHubWebhookIssuesStatusChangedEventBuilder builder() {
        return new GitHubWebhookIssuesStatusChangedEventBuilder();
    }

    public static GitHubWebhookIssuesStatusChangedEventBuilder builder(final GitHubWebhookIssuesStatusChangedEvent from) {
        return new GitHubWebhookIssuesStatusChangedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .status(from.status());
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder changes(final GitHubWebhookIssuesStatusChangedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEventBuilder status(final GitHubWebhookIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedEvent build() {
        return new GitHubWebhookIssuesStatusChangedEvent(changes, enterprise, installation, issue, organization, repository, sender, status);
    }
}
