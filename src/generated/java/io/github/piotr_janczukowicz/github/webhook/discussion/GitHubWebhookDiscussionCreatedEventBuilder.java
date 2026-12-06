package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionCreatedEventBuilder {

    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionCreatedEventBuilder() {}

    public static GitHubWebhookDiscussionCreatedEventBuilder builder() {
        return new GitHubWebhookDiscussionCreatedEventBuilder();
    }

    public static GitHubWebhookDiscussionCreatedEventBuilder builder(final GitHubWebhookDiscussionCreatedEvent from) {
        return new GitHubWebhookDiscussionCreatedEventBuilder()
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionCreatedEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionCreatedEvent build() {
        return new GitHubWebhookDiscussionCreatedEvent(discussion, enterprise, installation, organization, repository, sender);
    }
}
