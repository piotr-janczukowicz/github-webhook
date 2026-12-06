package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChanges;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesEditedEventBuilder {

    private GitHubWebhookIssuesEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssuesEditedIssue issue;
    private GitHubWebhookPullRequestLabeledLabel label;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesEditedEventBuilder() {}

    public static GitHubWebhookIssuesEditedEventBuilder builder() {
        return new GitHubWebhookIssuesEditedEventBuilder();
    }

    public static GitHubWebhookIssuesEditedEventBuilder builder(final GitHubWebhookIssuesEditedEvent from) {
        return new GitHubWebhookIssuesEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .label(from.label())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesEditedEventBuilder changes(final GitHubWebhookIssuesEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder issue(final GitHubWebhookIssuesEditedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder label(final GitHubWebhookPullRequestLabeledLabel label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesEditedEvent build() {
        return new GitHubWebhookIssuesEditedEvent(changes, enterprise, installation, issue, label, organization, repository, sender);
    }
}
