package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionLockedEventBuilder {

    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionLockedEventBuilder() {}

    public static GitHubWebhookDiscussionLockedEventBuilder builder() {
        return new GitHubWebhookDiscussionLockedEventBuilder();
    }

    public static GitHubWebhookDiscussionLockedEventBuilder builder(final GitHubWebhookDiscussionLockedEvent from) {
        return new GitHubWebhookDiscussionLockedEventBuilder()
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionLockedEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionLockedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionLockedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionLockedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionLockedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionLockedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionLockedEvent build() {
        return new GitHubWebhookDiscussionLockedEvent(discussion, enterprise, installation, organization, repository, sender);
    }
}
