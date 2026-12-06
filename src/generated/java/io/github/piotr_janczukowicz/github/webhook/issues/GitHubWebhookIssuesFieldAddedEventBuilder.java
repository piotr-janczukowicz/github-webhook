package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesFieldAddedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssue issue;
    private GitHubWebhookIssuesFieldAddedIssueField issueField;
    private GitHubWebhookIssuesFieldAddedIssueFieldValue issueFieldValue;
    private GitHubWebhookIssuesFieldAddedChanges changes;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesFieldAddedEventBuilder() {}

    public static GitHubWebhookIssuesFieldAddedEventBuilder builder() {
        return new GitHubWebhookIssuesFieldAddedEventBuilder();
    }

    public static GitHubWebhookIssuesFieldAddedEventBuilder builder(final GitHubWebhookIssuesFieldAddedEvent from) {
        return new GitHubWebhookIssuesFieldAddedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .issueField(from.issueField())
                .issueFieldValue(from.issueFieldValue())
                .changes(from.changes())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder issueField(final GitHubWebhookIssuesFieldAddedIssueField issueField) {
        this.issueField = issueField;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder issueFieldValue(final GitHubWebhookIssuesFieldAddedIssueFieldValue issueFieldValue) {
        this.issueFieldValue = issueFieldValue;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder changes(final GitHubWebhookIssuesFieldAddedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedEvent build() {
        return new GitHubWebhookIssuesFieldAddedEvent(enterprise, installation, issue, issueField, issueFieldValue, changes, organization, repository, sender);
    }
}
