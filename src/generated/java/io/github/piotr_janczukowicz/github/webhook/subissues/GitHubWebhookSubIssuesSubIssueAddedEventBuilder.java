package io.github.piotr_janczukowicz.github.webhook.subissues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSubIssuesSubIssueAddedEventBuilder {

    private Long subIssueId;
    private GitHubWebhookIssue subIssue;
    private GitHubWebhookRepository subIssueRepo;
    private long parentIssueId;
    private GitHubWebhookIssue parentIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSubIssuesSubIssueAddedEventBuilder() {}

    public static GitHubWebhookSubIssuesSubIssueAddedEventBuilder builder() {
        return new GitHubWebhookSubIssuesSubIssueAddedEventBuilder();
    }

    public static GitHubWebhookSubIssuesSubIssueAddedEventBuilder builder(final GitHubWebhookSubIssuesSubIssueAddedEvent from) {
        return new GitHubWebhookSubIssuesSubIssueAddedEventBuilder()
                .subIssueId(from.subIssueId())
                .subIssue(from.subIssue())
                .subIssueRepo(from.subIssueRepo())
                .parentIssueId(from.parentIssueId())
                .parentIssue(from.parentIssue())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder subIssueId(final Long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder subIssue(final GitHubWebhookIssue subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder subIssueRepo(final GitHubWebhookRepository subIssueRepo) {
        this.subIssueRepo = subIssueRepo;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder parentIssueId(final long parentIssueId) {
        this.parentIssueId = parentIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder parentIssue(final GitHubWebhookIssue parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueAddedEvent build() {
        return new GitHubWebhookSubIssuesSubIssueAddedEvent(subIssueId, subIssue, subIssueRepo, parentIssueId, parentIssue, installation, organization, repository, sender);
    }
}
