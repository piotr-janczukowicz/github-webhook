package io.github.piotr_janczukowicz.github.webhook.issuerelatesto;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder {

    private Long issueId;
    private GitHubWebhookIssue issue;
    private Long relatedIssueId;
    private GitHubWebhookIssue relatedIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder() {}

    public static GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder builder() {
        return new GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder();
    }

    public static GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder builder(final GitHubWebhookIssueRelatesToRelatesToRemovedEvent from) {
        return new GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder()
                .issueId(from.issueId())
                .issue(from.issue())
                .relatedIssueId(from.relatedIssueId())
                .relatedIssue(from.relatedIssue())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder issueId(final Long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder relatedIssueId(final Long relatedIssueId) {
        this.relatedIssueId = relatedIssueId;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder relatedIssue(final GitHubWebhookIssue relatedIssue) {
        this.relatedIssue = relatedIssue;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToRemovedEvent build() {
        return new GitHubWebhookIssueRelatesToRelatesToRemovedEvent(issueId, issue, relatedIssueId, relatedIssue, installation, organization, repository, sender);
    }
}
