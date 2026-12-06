package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssuesTypedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookIssue issue;
    private GitHubWebhookIssueType type;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssuesTypedEventBuilder() {}

    public static GitHubWebhookIssuesTypedEventBuilder builder() {
        return new GitHubWebhookIssuesTypedEventBuilder();
    }

    public static GitHubWebhookIssuesTypedEventBuilder builder(final GitHubWebhookIssuesTypedEvent from) {
        return new GitHubWebhookIssuesTypedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .issue(from.issue())
                .type(from.type())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssuesTypedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookIssuesTypedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssuesTypedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssuesTypedEventBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssuesTypedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssuesTypedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssuesTypedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssuesTypedEvent build() {
        return new GitHubWebhookIssuesTypedEvent(enterprise, installation, issue, type, organization, repository, sender);
    }
}
