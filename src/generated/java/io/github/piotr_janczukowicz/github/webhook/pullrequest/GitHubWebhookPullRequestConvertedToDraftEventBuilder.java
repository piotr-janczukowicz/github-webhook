package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestConvertedToDraftEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestConvertedToDraftEventBuilder() {}

    public static GitHubWebhookPullRequestConvertedToDraftEventBuilder builder() {
        return new GitHubWebhookPullRequestConvertedToDraftEventBuilder();
    }

    public static GitHubWebhookPullRequestConvertedToDraftEventBuilder builder(final GitHubWebhookPullRequestConvertedToDraftEvent from) {
        return new GitHubWebhookPullRequestConvertedToDraftEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder pullRequest(final GitHubWebhookPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestConvertedToDraftEvent build() {
        return new GitHubWebhookPullRequestConvertedToDraftEvent(enterprise, installation, number, organization, pullRequest, repository, sender);
    }
}
