package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDiscussionLabeledEventBuilder {

    private GitHubWebhookDiscussion discussion;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookPullRequestLabeledLabel label;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDiscussionLabeledEventBuilder() {}

    public static GitHubWebhookDiscussionLabeledEventBuilder builder() {
        return new GitHubWebhookDiscussionLabeledEventBuilder();
    }

    public static GitHubWebhookDiscussionLabeledEventBuilder builder(final GitHubWebhookDiscussionLabeledEvent from) {
        return new GitHubWebhookDiscussionLabeledEventBuilder()
                .discussion(from.discussion())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .label(from.label())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDiscussionLabeledEventBuilder discussion(final GitHubWebhookDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEventBuilder label(final GitHubWebhookPullRequestLabeledLabel label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDiscussionLabeledEvent build() {
        return new GitHubWebhookDiscussionLabeledEvent(discussion, enterprise, installation, label, organization, repository, sender);
    }
}
