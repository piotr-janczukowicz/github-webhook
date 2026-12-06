package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueCommentEditedChanges;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueCommentEditedEventBuilder {

    private GitHubWebhookIssueCommentEditedChanges changes;
    private GitHubWebhookIssueComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssueCommentEditedIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueCommentEditedEventBuilder() {}

    public static GitHubWebhookIssueCommentEditedEventBuilder builder() {
        return new GitHubWebhookIssueCommentEditedEventBuilder();
    }

    public static GitHubWebhookIssueCommentEditedEventBuilder builder(final GitHubWebhookIssueCommentEditedEvent from) {
        return new GitHubWebhookIssueCommentEditedEventBuilder()
                .changes(from.changes())
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueCommentEditedEventBuilder changes(final GitHubWebhookIssueCommentEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder comment(final GitHubWebhookIssueComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder issue(final GitHubWebhookIssueCommentEditedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueCommentEditedEvent build() {
        return new GitHubWebhookIssueCommentEditedEvent(changes, comment, enterprise, installation, issue, organization, repository, sender);
    }
}
