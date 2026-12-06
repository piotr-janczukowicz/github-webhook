package io.github.piotr_janczukowicz.github.webhook.subissues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSubIssuesParentIssueRemovedEventBuilder {

    private Long parentIssueId;
    private GitHubWebhookIssue parentIssue;
    private GitHubWebhookRepository parentIssueRepo;
    private long subIssueId;
    private GitHubWebhookIssue subIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSubIssuesParentIssueRemovedEventBuilder() {}

    public static GitHubWebhookSubIssuesParentIssueRemovedEventBuilder builder() {
        return new GitHubWebhookSubIssuesParentIssueRemovedEventBuilder();
    }

    public static GitHubWebhookSubIssuesParentIssueRemovedEventBuilder builder(final GitHubWebhookSubIssuesParentIssueRemovedEvent from) {
        return new GitHubWebhookSubIssuesParentIssueRemovedEventBuilder()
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

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder parentIssueId(final Long parentIssueId) {
        this.parentIssueId = parentIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder parentIssue(final GitHubWebhookIssue parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder parentIssueRepo(final GitHubWebhookRepository parentIssueRepo) {
        this.parentIssueRepo = parentIssueRepo;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder subIssueId(final long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder subIssue(final GitHubWebhookIssue subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSubIssuesParentIssueRemovedEvent build() {
        return new GitHubWebhookSubIssuesParentIssueRemovedEvent(parentIssueId, parentIssue, parentIssueRepo, subIssueId, subIssue, installation, organization, repository, sender);
    }
}
