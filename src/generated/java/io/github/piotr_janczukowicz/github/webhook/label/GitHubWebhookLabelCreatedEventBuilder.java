package io.github.piotr_janczukowicz.github.webhook.label;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookLabelCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookPullRequestLabeledLabel label;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookLabelCreatedEventBuilder() {}

    public static GitHubWebhookLabelCreatedEventBuilder builder() {
        return new GitHubWebhookLabelCreatedEventBuilder();
    }

    public static GitHubWebhookLabelCreatedEventBuilder builder(final GitHubWebhookLabelCreatedEvent from) {
        return new GitHubWebhookLabelCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .label(from.label())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookLabelCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookLabelCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookLabelCreatedEventBuilder label(final GitHubWebhookPullRequestLabeledLabel label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookLabelCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookLabelCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookLabelCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookLabelCreatedEvent build() {
        return new GitHubWebhookLabelCreatedEvent(enterprise, installation, label, organization, repository, sender);
    }
}
