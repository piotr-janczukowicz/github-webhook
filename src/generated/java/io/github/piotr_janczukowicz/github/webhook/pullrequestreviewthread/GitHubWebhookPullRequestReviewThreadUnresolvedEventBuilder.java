package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest pullRequest;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookPullRequestReviewThreadUnresolvedThread thread;
    private Instant updatedAt;

    private GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder() {}

    public static GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder builder() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder();
    }

    public static GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder builder(final GitHubWebhookPullRequestReviewThreadUnresolvedEvent from) {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .pullRequest(from.pullRequest())
                .repository(from.repository())
                .sender(from.sender())
                .thread(from.thread())
                .updatedAt(from.updatedAt());
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder pullRequest(final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder thread(final GitHubWebhookPullRequestReviewThreadUnresolvedThread thread) {
        this.thread = thread;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedEvent build() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedEvent(enterprise, installation, organization, pullRequest, repository, sender, thread, updatedAt);
    }
}
