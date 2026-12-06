package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestReviewThreadResolvedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimplePullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookPullRequestReviewThreadResolvedThread thread;
    private Instant updatedAt;

    private GitHubWebhookPullRequestReviewThreadResolvedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewThreadResolvedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewThreadResolvedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewThreadResolvedEventBuilder builder(final GitHubWebhookPullRequestReviewThreadResolvedEvent from) {
        return new GitHubWebhookPullRequestReviewThreadResolvedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender())
                .thread(from.thread())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder pullRequest(final GitHubWebhookSimplePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder thread(final GitHubWebhookPullRequestReviewThreadResolvedThread thread) {
        this.thread = thread;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedEvent build() {
        return new GitHubWebhookPullRequestReviewThreadResolvedEvent(enterprise, installation, organization, pullRequest, repository, sender, thread, updatedAt);
    }
}
