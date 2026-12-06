package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionCommentCreatedEventBuilder {

    private GitHubWebhookDiscussionCommentEditedComment comment;
    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionCommentCreatedEventBuilder() {}

    public static GitHubWebhookDiscussionCommentCreatedEventBuilder builder() {
        return new GitHubWebhookDiscussionCommentCreatedEventBuilder();
    }

    public static GitHubWebhookDiscussionCommentCreatedEventBuilder builder(final GitHubWebhookDiscussionCommentCreatedEvent from) {
        return new GitHubWebhookDiscussionCommentCreatedEventBuilder()
                .comment(from.comment())
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder comment(final GitHubWebhookDiscussionCommentEditedComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionCommentCreatedEvent build() {
        return new GitHubWebhookDiscussionCommentCreatedEvent(comment, discussion, enterprise, installation, organization, repository, sender);
    }
}
