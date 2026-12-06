package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestEditedEventBuilder {

    private GitHubWebhookPullRequestEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestEditedEventBuilder() {}

    public static GitHubWebhookPullRequestEditedEventBuilder builder() {
        return new GitHubWebhookPullRequestEditedEventBuilder();
    }

    public static GitHubWebhookPullRequestEditedEventBuilder builder(final GitHubWebhookPullRequestEditedEvent from) {
        return new GitHubWebhookPullRequestEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestEditedEventBuilder changes(final GitHubWebhookPullRequestEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder pullRequest(final GitHubWebhookPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestEditedEvent build() {
        return new GitHubWebhookPullRequestEditedEvent(changes, enterprise, installation, number, organization, pullRequest, repository, sender);
    }
}
