package io.github.piotr_janczukowicz.github.webhook.subissues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSubIssuesSubIssueRemovedEventBuilder {

    private Long subIssueId;
    private GitHubWebhookIssue subIssue;
    private GitHubWebhookRepository subIssueRepo;
    private long parentIssueId;
    private GitHubWebhookIssue parentIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSubIssuesSubIssueRemovedEventBuilder() {}

    public static GitHubWebhookSubIssuesSubIssueRemovedEventBuilder builder() {
        return new GitHubWebhookSubIssuesSubIssueRemovedEventBuilder();
    }

    public static GitHubWebhookSubIssuesSubIssueRemovedEventBuilder builder(final GitHubWebhookSubIssuesSubIssueRemovedEvent from) {
        return new GitHubWebhookSubIssuesSubIssueRemovedEventBuilder()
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

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder subIssueId(final Long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder subIssue(final GitHubWebhookIssue subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder subIssueRepo(final GitHubWebhookRepository subIssueRepo) {
        this.subIssueRepo = subIssueRepo;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder parentIssueId(final long parentIssueId) {
        this.parentIssueId = parentIssueId;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder parentIssue(final GitHubWebhookIssue parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSubIssuesSubIssueRemovedEvent build() {
        return new GitHubWebhookSubIssuesSubIssueRemovedEvent(subIssueId, subIssue, subIssueRepo, parentIssueId, parentIssue, installation, organization, repository, sender);
    }
}
