package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionCategoryChangedEventBuilder {

    private GitHubWebhookDiscussionCategoryChangedChanges changes;
    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionCategoryChangedEventBuilder() {}

    public static GitHubWebhookDiscussionCategoryChangedEventBuilder builder() {
        return new GitHubWebhookDiscussionCategoryChangedEventBuilder();
    }

    public static GitHubWebhookDiscussionCategoryChangedEventBuilder builder(final GitHubWebhookDiscussionCategoryChangedEvent from) {
        return new GitHubWebhookDiscussionCategoryChangedEventBuilder()
                .changes(from.changes())
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder changes(final GitHubWebhookDiscussionCategoryChangedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedEvent build() {
        return new GitHubWebhookDiscussionCategoryChangedEvent(changes, discussion, enterprise, installation, organization, repository, sender);
    }
}
