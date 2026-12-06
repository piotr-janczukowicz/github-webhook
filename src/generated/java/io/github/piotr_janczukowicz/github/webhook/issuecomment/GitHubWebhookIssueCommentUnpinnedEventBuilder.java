package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueCommentUnpinnedEventBuilder {

    private GitHubWebhookIssueComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueCommentUnpinnedEventBuilder() {}

    public static GitHubWebhookIssueCommentUnpinnedEventBuilder builder() {
        return new GitHubWebhookIssueCommentUnpinnedEventBuilder();
    }

    public static GitHubWebhookIssueCommentUnpinnedEventBuilder builder(final GitHubWebhookIssueCommentUnpinnedEvent from) {
        return new GitHubWebhookIssueCommentUnpinnedEventBuilder()
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder comment(final GitHubWebhookIssueComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueCommentUnpinnedEvent build() {
        return new GitHubWebhookIssueCommentUnpinnedEvent(comment, enterprise, installation, issue, organization, repository, sender);
    }
}
