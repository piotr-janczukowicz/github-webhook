package io.github.piotr_janczukowicz.github.webhook.commitcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCommitCommentCreatedEventBuilder {

    private GitHubWebhookCommitCommentCreatedComment comment;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCommitCommentCreatedEventBuilder() {}

    public static GitHubWebhookCommitCommentCreatedEventBuilder builder() {
        return new GitHubWebhookCommitCommentCreatedEventBuilder();
    }

    public static GitHubWebhookCommitCommentCreatedEventBuilder builder(final GitHubWebhookCommitCommentCreatedEvent from) {
        return new GitHubWebhookCommitCommentCreatedEventBuilder()
                .comment(from.comment())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCommitCommentCreatedEventBuilder comment(final GitHubWebhookCommitCommentCreatedComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCommitCommentCreatedEvent build() {
        return new GitHubWebhookCommitCommentCreatedEvent(comment, enterprise, installation, organization, repository, sender);
    }
}
