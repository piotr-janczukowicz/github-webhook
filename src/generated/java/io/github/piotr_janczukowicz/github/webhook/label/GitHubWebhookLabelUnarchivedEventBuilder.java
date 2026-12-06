package io.github.piotr_janczukowicz.github.webhook.label;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookLabelUnarchivedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookPullRequestLabeledLabel label;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookLabelUnarchivedEventBuilder() {}

    public static GitHubWebhookLabelUnarchivedEventBuilder builder() {
        return new GitHubWebhookLabelUnarchivedEventBuilder();
    }

    public static GitHubWebhookLabelUnarchivedEventBuilder builder(final GitHubWebhookLabelUnarchivedEvent from) {
        return new GitHubWebhookLabelUnarchivedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .label(from.label())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookLabelUnarchivedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookLabelUnarchivedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookLabelUnarchivedEventBuilder label(final GitHubWebhookPullRequestLabeledLabel label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookLabelUnarchivedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookLabelUnarchivedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookLabelUnarchivedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookLabelUnarchivedEvent build() {
        return new GitHubWebhookLabelUnarchivedEvent(enterprise, installation, label, organization, repository, sender);
    }
}
