package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPullRequestUnlabeledEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookPullRequestLabeledLabel label;
    private int number;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestUnlabeledPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPullRequestUnlabeledEventBuilder() {}

    public static GitHubWebhookPullRequestUnlabeledEventBuilder builder() {
        return new GitHubWebhookPullRequestUnlabeledEventBuilder();
    }

    public static GitHubWebhookPullRequestUnlabeledEventBuilder builder(final GitHubWebhookPullRequestUnlabeledEvent from) {
        return new GitHubWebhookPullRequestUnlabeledEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .label(from.label())
                .number(from.number())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder label(final GitHubWebhookPullRequestLabeledLabel label) {
        this.label = label;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder pullRequest(final GitHubWebhookPullRequestUnlabeledPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestUnlabeledEvent build() {
        return new GitHubWebhookPullRequestUnlabeledEvent(enterprise, installation, label, number, organization, pullRequest, repository, sender);
    }
}
