package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueCommentDeletedEventBuilder {

    private GitHubWebhookIssueComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssueCommentDeletedIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueCommentDeletedEventBuilder() {}

    public static GitHubWebhookIssueCommentDeletedEventBuilder builder() {
        return new GitHubWebhookIssueCommentDeletedEventBuilder();
    }

    public static GitHubWebhookIssueCommentDeletedEventBuilder builder(final GitHubWebhookIssueCommentDeletedEvent from) {
        return new GitHubWebhookIssueCommentDeletedEventBuilder()
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder comment(final GitHubWebhookIssueComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder issue(final GitHubWebhookIssueCommentDeletedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueCommentDeletedEvent build() {
        return new GitHubWebhookIssueCommentDeletedEvent(comment, enterprise, installation, issue, organization, repository, sender);
    }
}
