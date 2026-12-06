package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder {

    private Long blockedIssueId;
    private GitHubWebhookIssue blockedIssue;
    private Long blockingIssueId;
    private GitHubWebhookIssue blockingIssue;
    private GitHubWebhookRepository blockingIssueRepo;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder() {}

    public static GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder builder() {
        return new GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder();
    }

    public static GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder builder(final GitHubWebhookIssueDependenciesBlockedByAddedEvent from) {
        return new GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder()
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

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder blockedIssueId(final Long blockedIssueId) {
        this.blockedIssueId = blockedIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder blockedIssue(final GitHubWebhookIssue blockedIssue) {
        this.blockedIssue = blockedIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder blockingIssueId(final Long blockingIssueId) {
        this.blockingIssueId = blockingIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder blockingIssue(final GitHubWebhookIssue blockingIssue) {
        this.blockingIssue = blockingIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder blockingIssueRepo(final GitHubWebhookRepository blockingIssueRepo) {
        this.blockingIssueRepo = blockingIssueRepo;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockedByAddedEvent build() {
        return new GitHubWebhookIssueDependenciesBlockedByAddedEvent(blockedIssueId, blockedIssue, blockingIssueId, blockingIssue, blockingIssueRepo, installation, organization, repository, sender);
    }
}
