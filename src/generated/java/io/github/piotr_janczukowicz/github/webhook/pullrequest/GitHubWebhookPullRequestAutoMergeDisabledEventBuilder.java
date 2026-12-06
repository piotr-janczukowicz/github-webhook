package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestAutoMergeDisabledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestAutoMergeDisabledPullRequest pullRequest;
    private String reason;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestAutoMergeDisabledEventBuilder() {}

    public static GitHubWebhookPullRequestAutoMergeDisabledEventBuilder builder() {
        return new GitHubWebhookPullRequestAutoMergeDisabledEventBuilder();
    }

    public static GitHubWebhookPullRequestAutoMergeDisabledEventBuilder builder(final GitHubWebhookPullRequestAutoMergeDisabledEvent from) {
        return new GitHubWebhookPullRequestAutoMergeDisabledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .reason(from.reason())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder pullRequest(final GitHubWebhookPullRequestAutoMergeDisabledPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledEvent build() {
        return new GitHubWebhookPullRequestAutoMergeDisabledEvent(enterprise, installation, number, organization, pullRequest, reason, repository, sender);
    }
}
