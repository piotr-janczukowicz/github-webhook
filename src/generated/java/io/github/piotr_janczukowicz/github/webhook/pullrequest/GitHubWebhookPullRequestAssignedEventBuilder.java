package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookPullRequestAssignedEventBuilder {

    private GitHubWebhookUser assignee;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestAssignedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestAssignedEventBuilder() {}

    public static GitHubWebhookPullRequestAssignedEventBuilder builder() {
        return new GitHubWebhookPullRequestAssignedEventBuilder();
    }

    public static GitHubWebhookPullRequestAssignedEventBuilder builder(final GitHubWebhookPullRequestAssignedEvent from) {
        return new GitHubWebhookPullRequestAssignedEventBuilder()
                .assignee(from.assignee())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestAssignedEventBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder pullRequest(final GitHubWebhookPullRequestAssignedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestAssignedEvent build() {
        return new GitHubWebhookPullRequestAssignedEvent(assignee, enterprise, installation, number, organization, pullRequest, repository, sender);
    }
}
