package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionAnsweredEventBuilder {

    private GitHubWebhookDiscussionAnsweredAnswer answer;
    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionAnsweredEventBuilder() {}

    public static GitHubWebhookDiscussionAnsweredEventBuilder builder() {
        return new GitHubWebhookDiscussionAnsweredEventBuilder();
    }

    public static GitHubWebhookDiscussionAnsweredEventBuilder builder(final GitHubWebhookDiscussionAnsweredEvent from) {
        return new GitHubWebhookDiscussionAnsweredEventBuilder()
                .answer(from.answer())
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder answer(final GitHubWebhookDiscussionAnsweredAnswer answer) {
        this.answer = answer;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionAnsweredEvent build() {
        return new GitHubWebhookDiscussionAnsweredEvent(answer, discussion, enterprise, installation, organization, repository, sender);
    }
}
