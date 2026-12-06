package io.github.piotr_janczukowicz.github.webhook.subissues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSubIssuesParentIssueAddedEventBuilder {

    private Long parentIssueId;
    private GitHubWebhookIssue parentIssue;
    private GitHubWebhookRepository parentIssueRepo;
    private long subIssueId;
    private GitHubWebhookIssue subIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSubIssuesParentIssueAddedEventBuilder() {}

    public static GitHubWebhookSubIssuesParentIssueAddedEventBuilder builder() {
        return new GitHubWebhookSubIssuesParentIssueAddedEventBuilder();
    }

    public static GitHubWebhookSubIssuesParentIssueAddedEventBuilder builder(final GitHubWebhookSubIssuesParentIssueAddedEvent from) {
        return new GitHubWebhookSubIssuesParentIssueAddedEventBuilder()
                .parentIssueId(from.parentIssueId())
                .parentIssue(from.parentIssue())
                .parentIssueRepo(from.parentIssueRepo())
                .subIssueId(from.subIssueId())
                .subIssue(from.subIssue())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder parentIssueId(final Long parentIssueId) {
        this.parentIssueId = parentIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder parentIssue(final GitHubWebhookIssue parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder parentIssueRepo(final GitHubWebhookRepository parentIssueRepo) {
        this.parentIssueRepo = parentIssueRepo;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder subIssueId(final long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder subIssue(final GitHubWebhookIssue subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueAddedEvent build() {
        return new GitHubWebhookSubIssuesParentIssueAddedEvent(parentIssueId, parentIssue, parentIssueRepo, subIssueId, subIssue, installation, organization, repository, sender);
    }
}
