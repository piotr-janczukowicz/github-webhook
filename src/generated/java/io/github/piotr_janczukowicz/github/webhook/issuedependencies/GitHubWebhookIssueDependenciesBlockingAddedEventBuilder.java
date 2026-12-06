package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueDependenciesBlockingAddedEventBuilder {

    private Long blockedIssueId;
    private GitHubWebhookIssue blockedIssue;
    private GitHubWebhookRepository blockedIssueRepo;
    private Long blockingIssueId;
    private GitHubWebhookIssue blockingIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueDependenciesBlockingAddedEventBuilder() {}

    public static GitHubWebhookIssueDependenciesBlockingAddedEventBuilder builder() {
        return new GitHubWebhookIssueDependenciesBlockingAddedEventBuilder();
    }

    public static GitHubWebhookIssueDependenciesBlockingAddedEventBuilder builder(final GitHubWebhookIssueDependenciesBlockingAddedEvent from) {
        return new GitHubWebhookIssueDependenciesBlockingAddedEventBuilder()
                .blockedIssueId(from.blockedIssueId())
                .blockedIssue(from.blockedIssue())
                .blockedIssueRepo(from.blockedIssueRepo())
                .blockingIssueId(from.blockingIssueId())
                .blockingIssue(from.blockingIssue())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder blockedIssueId(final Long blockedIssueId) {
        this.blockedIssueId = blockedIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder blockedIssue(final GitHubWebhookIssue blockedIssue) {
        this.blockedIssue = blockedIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder blockedIssueRepo(final GitHubWebhookRepository blockedIssueRepo) {
        this.blockedIssueRepo = blockedIssueRepo;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder blockingIssueId(final Long blockingIssueId) {
        this.blockingIssueId = blockingIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder blockingIssue(final GitHubWebhookIssue blockingIssue) {
        this.blockingIssue = blockingIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingAddedEvent build() {
        return new GitHubWebhookIssueDependenciesBlockingAddedEvent(blockedIssueId, blockedIssue, blockedIssueRepo, blockingIssueId, blockingIssue, installation, organization, repository, sender);
    }
}
