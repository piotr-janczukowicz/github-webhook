package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesTransferredEventBuilder {

    private GitHubWebhookIssuesTransferredChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssuesPinnedIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesTransferredEventBuilder() {}

    public static GitHubWebhookIssuesTransferredEventBuilder builder() {
        return new GitHubWebhookIssuesTransferredEventBuilder();
    }

    public static GitHubWebhookIssuesTransferredEventBuilder builder(final GitHubWebhookIssuesTransferredEvent from) {
        return new GitHubWebhookIssuesTransferredEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesTransferredEventBuilder changes(final GitHubWebhookIssuesTransferredChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookIssuesTransferredEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesTransferredEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesTransferredEventBuilder issue(final GitHubWebhookIssuesPinnedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesTransferredEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesTransferredEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesTransferredEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesTransferredEvent build() {
        return new GitHubWebhookIssuesTransferredEvent(changes, enterprise, installation, issue, organization, repository, sender);
    }
}
