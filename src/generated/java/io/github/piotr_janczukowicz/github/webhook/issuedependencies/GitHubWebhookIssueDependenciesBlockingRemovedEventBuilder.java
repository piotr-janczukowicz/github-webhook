package io.github.piotr_janczukowicz.github.webhook.issuedependencies;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder {

    private Long blockedIssueId;
    private GitHubWebhookIssue blockedIssue;
    private GitHubWebhookRepository blockedIssueRepo;
    private Long blockingIssueId;
    private GitHubWebhookIssue blockingIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder() {}

    public static GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder builder() {
        return new GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder();
    }

    public static GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder builder(final GitHubWebhookIssueDependenciesBlockingRemovedEvent from) {
        return new GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder()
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

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder blockedIssueId(final Long blockedIssueId) {
        this.blockedIssueId = blockedIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder blockedIssue(final GitHubWebhookIssue blockedIssue) {
        this.blockedIssue = blockedIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder blockedIssueRepo(final GitHubWebhookRepository blockedIssueRepo) {
        this.blockedIssueRepo = blockedIssueRepo;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder blockingIssueId(final Long blockingIssueId) {
        this.blockingIssueId = blockingIssueId;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder blockingIssue(final GitHubWebhookIssue blockingIssue) {
        this.blockingIssue = blockingIssue;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueDependenciesBlockingRemovedEvent build() {
        return new GitHubWebhookIssueDependenciesBlockingRemovedEvent(blockedIssueId, blockedIssue, blockedIssueRepo, blockingIssueId, blockingIssue, installation, organization, repository, sender);
    }
}
