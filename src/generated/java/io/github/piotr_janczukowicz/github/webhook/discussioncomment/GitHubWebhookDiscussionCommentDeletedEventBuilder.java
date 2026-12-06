package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionCommentDeletedEventBuilder {

    private GitHubWebhookDiscussionCommentEditedComment comment;
    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionCommentDeletedEventBuilder() {}

    public static GitHubWebhookDiscussionCommentDeletedEventBuilder builder() {
        return new GitHubWebhookDiscussionCommentDeletedEventBuilder();
    }

    public static GitHubWebhookDiscussionCommentDeletedEventBuilder builder(final GitHubWebhookDiscussionCommentDeletedEvent from) {
        return new GitHubWebhookDiscussionCommentDeletedEventBuilder()
                .comment(from.comment())
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder comment(final GitHubWebhookDiscussionCommentEditedComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionCommentDeletedEvent build() {
        return new GitHubWebhookDiscussionCommentDeletedEvent(comment, discussion, enterprise, installation, organization, repository, sender);
    }
}
