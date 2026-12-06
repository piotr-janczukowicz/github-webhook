package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionCommentEditedEventBuilder {

    private GitHubWebhookDiscussionCommentEditedChanges changes;
    private GitHubWebhookDiscussionCommentEditedComment comment;
    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionCommentEditedEventBuilder() {}

    public static GitHubWebhookDiscussionCommentEditedEventBuilder builder() {
        return new GitHubWebhookDiscussionCommentEditedEventBuilder();
    }

    public static GitHubWebhookDiscussionCommentEditedEventBuilder builder(final GitHubWebhookDiscussionCommentEditedEvent from) {
        return new GitHubWebhookDiscussionCommentEditedEventBuilder()
                .changes(from.changes())
                .comment(from.comment())
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder changes(final GitHubWebhookDiscussionCommentEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder comment(final GitHubWebhookDiscussionCommentEditedComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedEvent build() {
        return new GitHubWebhookDiscussionCommentEditedEvent(changes, comment, discussion, enterprise, installation, organization, repository, sender);
    }
}
