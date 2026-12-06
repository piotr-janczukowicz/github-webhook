package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionUnansweredEventBuilder {

    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookDiscussionAnsweredAnswer oldAnswer;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionUnansweredEventBuilder() {}

    public static GitHubWebhookDiscussionUnansweredEventBuilder builder() {
        return new GitHubWebhookDiscussionUnansweredEventBuilder();
    }

    public static GitHubWebhookDiscussionUnansweredEventBuilder builder(final GitHubWebhookDiscussionUnansweredEvent from) {
        return new GitHubWebhookDiscussionUnansweredEventBuilder()
                .discussion(from.discussion())
                .oldAnswer(from.oldAnswer())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionUnansweredEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionUnansweredEventBuilder oldAnswer(final GitHubWebhookDiscussionAnsweredAnswer oldAnswer) {
        this.oldAnswer = oldAnswer;
        return this;
    }

    public GitHubWebhookDiscussionUnansweredEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionUnansweredEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionUnansweredEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionUnansweredEvent build() {
        return new GitHubWebhookDiscussionUnansweredEvent(discussion, oldAnswer, organization, repository, sender);
    }
}
