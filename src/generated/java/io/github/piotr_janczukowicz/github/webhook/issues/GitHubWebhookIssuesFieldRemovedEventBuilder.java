package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesFieldRemovedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssue issue;
    private GitHubWebhookIssuesFieldAddedIssueField issueField;
    private GitHubWebhookIssuesFieldAddedIssueFieldValue issueFieldValue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesFieldRemovedEventBuilder() {}

    public static GitHubWebhookIssuesFieldRemovedEventBuilder builder() {
        return new GitHubWebhookIssuesFieldRemovedEventBuilder();
    }

    public static GitHubWebhookIssuesFieldRemovedEventBuilder builder(final GitHubWebhookIssuesFieldRemovedEvent from) {
        return new GitHubWebhookIssuesFieldRemovedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .issueField(from.issueField())
                .issueFieldValue(from.issueFieldValue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder issueField(final GitHubWebhookIssuesFieldAddedIssueField issueField) {
        this.issueField = issueField;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder issueFieldValue(final GitHubWebhookIssuesFieldAddedIssueFieldValue issueFieldValue) {
        this.issueFieldValue = issueFieldValue;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesFieldRemovedEvent build() {
        return new GitHubWebhookIssuesFieldRemovedEvent(enterprise, installation, issue, issueField, issueFieldValue, organization, repository, sender);
    }
}
