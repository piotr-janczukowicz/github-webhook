package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestAutoMergeEnabledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestAutoMergeEnabledPullRequest pullRequest;
    private String reason;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestAutoMergeEnabledEventBuilder() {}

    public static GitHubWebhookPullRequestAutoMergeEnabledEventBuilder builder() {
        return new GitHubWebhookPullRequestAutoMergeEnabledEventBuilder();
    }

    public static GitHubWebhookPullRequestAutoMergeEnabledEventBuilder builder(final GitHubWebhookPullRequestAutoMergeEnabledEvent from) {
        return new GitHubWebhookPullRequestAutoMergeEnabledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .reason(from.reason())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder pullRequest(final GitHubWebhookPullRequestAutoMergeEnabledPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeEnabledEvent build() {
        return new GitHubWebhookPullRequestAutoMergeEnabledEvent(enterprise, installation, number, organization, pullRequest, reason, repository, sender);
    }
}
