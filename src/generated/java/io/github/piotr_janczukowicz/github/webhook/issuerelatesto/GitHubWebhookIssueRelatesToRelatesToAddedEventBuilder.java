package io.github.piotr_janczukowicz.github.webhook.issuerelatesto;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder {

    private Long issueId;
    private GitHubWebhookIssue issue;
    private Long relatedIssueId;
    private GitHubWebhookIssue relatedIssue;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder() {}

    public static GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder builder() {
        return new GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder();
    }

    public static GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder builder(final GitHubWebhookIssueRelatesToRelatesToAddedEvent from) {
        return new GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder()
                .issueId(from.issueId())
                .issue(from.issue())
                .relatedIssueId(from.relatedIssueId())
                .relatedIssue(from.relatedIssue())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder issueId(final Long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder issue(final GitHubWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder relatedIssueId(final Long relatedIssueId) {
        this.relatedIssueId = relatedIssueId;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder relatedIssue(final GitHubWebhookIssue relatedIssue) {
        this.relatedIssue = relatedIssue;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookIssueRelatesToRelatesToAddedEvent build() {
        return new GitHubWebhookIssueRelatesToRelatesToAddedEvent(issueId, issue, relatedIssueId, relatedIssue, installation, organization, repository, sender);
    }
}
