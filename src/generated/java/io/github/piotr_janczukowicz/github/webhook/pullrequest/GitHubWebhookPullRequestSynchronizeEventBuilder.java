package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestSynchronizeEventBuilder {

    private String after;
    private String before;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestSynchronizePullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestSynchronizeEventBuilder() {}

    public static GitHubWebhookPullRequestSynchronizeEventBuilder builder() {
        return new GitHubWebhookPullRequestSynchronizeEventBuilder();
    }

    public static GitHubWebhookPullRequestSynchronizeEventBuilder builder(final GitHubWebhookPullRequestSynchronizeEvent from) {
        return new GitHubWebhookPullRequestSynchronizeEventBuilder()
                .after(from.after())
                .before(from.before())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder pullRequest(final GitHubWebhookPullRequestSynchronizePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestSynchronizeEvent build() {
        return new GitHubWebhookPullRequestSynchronizeEvent(after, before, enterprise, installation, number, organization, pullRequest, repository, sender);
    }
}
