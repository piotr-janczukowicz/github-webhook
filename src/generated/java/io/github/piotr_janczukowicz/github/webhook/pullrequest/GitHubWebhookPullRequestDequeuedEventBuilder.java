package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestDequeuedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestDequeuedPullRequest pullRequest;
    private GitHubWebhookPullRequestDequeuedReason reason;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestDequeuedEventBuilder() {}

    public static GitHubWebhookPullRequestDequeuedEventBuilder builder() {
        return new GitHubWebhookPullRequestDequeuedEventBuilder();
    }

    public static GitHubWebhookPullRequestDequeuedEventBuilder builder(final GitHubWebhookPullRequestDequeuedEvent from) {
        return new GitHubWebhookPullRequestDequeuedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .reason(from.reason())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder pullRequest(final GitHubWebhookPullRequestDequeuedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder reason(final GitHubWebhookPullRequestDequeuedReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestDequeuedEvent build() {
        return new GitHubWebhookPullRequestDequeuedEvent(enterprise, installation, number, organization, pullRequest, reason, repository, sender);
    }
}
