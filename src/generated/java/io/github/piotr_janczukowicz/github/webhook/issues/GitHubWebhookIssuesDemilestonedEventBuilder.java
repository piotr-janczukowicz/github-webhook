package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesDemilestonedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssuesDemilestonedIssue issue;
    private GitHubWebhookMilestone milestone;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesDemilestonedEventBuilder() {}

    public static GitHubWebhookIssuesDemilestonedEventBuilder builder() {
        return new GitHubWebhookIssuesDemilestonedEventBuilder();
    }

    public static GitHubWebhookIssuesDemilestonedEventBuilder builder(final GitHubWebhookIssuesDemilestonedEvent from) {
        return new GitHubWebhookIssuesDemilestonedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .milestone(from.milestone())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder issue(final GitHubWebhookIssuesDemilestonedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesDemilestonedEvent build() {
        return new GitHubWebhookIssuesDemilestonedEvent(enterprise, installation, issue, milestone, organization, repository, sender);
    }
}
