package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueCommentCreatedEventBuilder {

    private GitHubWebhookIssueCommentCreatedComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssueCommentCreatedIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueCommentCreatedEventBuilder() {}

    public static GitHubWebhookIssueCommentCreatedEventBuilder builder() {
        return new GitHubWebhookIssueCommentCreatedEventBuilder();
    }

    public static GitHubWebhookIssueCommentCreatedEventBuilder builder(final GitHubWebhookIssueCommentCreatedEvent from) {
        return new GitHubWebhookIssueCommentCreatedEventBuilder()
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder comment(final GitHubWebhookIssueCommentCreatedComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder issue(final GitHubWebhookIssueCommentCreatedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueCommentCreatedEvent build() {
        return new GitHubWebhookIssueCommentCreatedEvent(comment, enterprise, installation, issue, organization, repository, sender);
    }
}
