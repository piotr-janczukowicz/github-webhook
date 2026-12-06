package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestUnlockedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestUnlockedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestUnlockedEventBuilder() {}

    public static GitHubWebhookPullRequestUnlockedEventBuilder builder() {
        return new GitHubWebhookPullRequestUnlockedEventBuilder();
    }

    public static GitHubWebhookPullRequestUnlockedEventBuilder builder(final GitHubWebhookPullRequestUnlockedEvent from) {
        return new GitHubWebhookPullRequestUnlockedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder pullRequest(final GitHubWebhookPullRequestUnlockedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestUnlockedEvent build() {
        return new GitHubWebhookPullRequestUnlockedEvent(enterprise, installation, number, organization, pullRequest, repository, sender);
    }
}
