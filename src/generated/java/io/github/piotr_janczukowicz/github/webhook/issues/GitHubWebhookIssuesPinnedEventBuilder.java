package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesPinnedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssuesPinnedIssue issue;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesPinnedEventBuilder() {}

    public static GitHubWebhookIssuesPinnedEventBuilder builder() {
        return new GitHubWebhookIssuesPinnedEventBuilder();
    }

    public static GitHubWebhookIssuesPinnedEventBuilder builder(final GitHubWebhookIssuesPinnedEvent from) {
        return new GitHubWebhookIssuesPinnedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesPinnedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesPinnedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesPinnedEventBuilder issue(final GitHubWebhookIssuesPinnedIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesPinnedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesPinnedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesPinnedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesPinnedEvent build() {
        return new GitHubWebhookIssuesPinnedEvent(enterprise, installation, issue, organization, repository, sender);
    }
}
