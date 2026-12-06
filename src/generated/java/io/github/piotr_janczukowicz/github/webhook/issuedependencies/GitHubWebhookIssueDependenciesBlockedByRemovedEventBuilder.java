package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder {

    private Long blockedIssueId;
    private GitHubWebhookIssue blockedIssue;
    private Long blockingIssueId;
    private GitHubWebhookIssue blockingIssue;
    private GitHubWebhookRepository blockingIssueRepo;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder() {}

    public static GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder builder() {
        return new GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder();
    }

    public static GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder builder(final GitHubWebhookIssueDependenciesBlockedByRemovedEvent from) {
        return new GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder()
                .blockedIssueId(from.blockedIssueId())
                .blockedIssue(from.blockedIssue())
                .blockingIssueId(from.blockingIssueId())
                .blockingIssue(from.blockingIssue())
                .blockingIssueRepo(from.blockingIssueRepo())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder blockedIssueId(final Long blockedIssueId) {
        this.blockedIssueId = blockedIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder blockedIssue(final GitHubWebhookIssue blockedIssue) {
        this.blockedIssue = blockedIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder blockingIssueId(final Long blockingIssueId) {
        this.blockingIssueId = blockingIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder blockingIssue(final GitHubWebhookIssue blockingIssue) {
        this.blockingIssue = blockingIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder blockingIssueRepo(final GitHubWebhookRepository blockingIssueRepo) {
        this.blockingIssueRepo = blockingIssueRepo;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByRemovedEvent build() {
        return new GitHubWebhookIssueDependenciesBlockedByRemovedEvent(blockedIssueId, blockedIssue, blockingIssueId, blockingIssue, blockingIssueRepo, installation, organization, repository, sender);
    }
}
