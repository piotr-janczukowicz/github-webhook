package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder {

    private String ghsaId;
    private String cveId;
    private String url;
    private String htmlUrl;
    private String summary;
    private String description;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity severity;
    private GitHubWebhookSimpleUser author;
    private GitHubWebhookSimpleUser publisher;
    private List<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier> identifiers;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState state;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant publishedAt;
    private Instant closedAt;
    private Instant withdrawnAt;
    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission submission;
    private List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability> vulnerabilities;
    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes;
    private List<String> cweIds;
    private List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit> credits;
    private List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed> creditsDetailed;
    private List<GitHubWebhookSimpleUser> collaboratingUsers;
    private List<GitHubWebhookTeam> collaboratingTeams;
    private GitHubWebhookSimpleRepository privateFork;

    private GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder() {}

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder builder() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder();
    }

    public static GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder builder(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory from) {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder()
                .ghsaId(from.ghsaId())
                .cveId(from.cveId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .summary(from.summary())
                .description(from.description())
                .severity(from.severity())
                .author(from.author())
                .publisher(from.publisher())
                .identifiers(from.identifiers())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .publishedAt(from.publishedAt())
                .closedAt(from.closedAt())
                .withdrawnAt(from.withdrawnAt())
                .submission(from.submission())
                .vulnerabilities(from.vulnerabilities())
                .cvssSeverities(from.cvssSeverities())
                .cwes(from.cwes())
                .cweIds(from.cweIds())
                .credits(from.credits())
                .creditsDetailed(from.creditsDetailed())
                .collaboratingUsers(from.collaboratingUsers())
                .collaboratingTeams(from.collaboratingTeams())
                .privateFork(from.privateFork());
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder severity(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder author(final GitHubWebhookSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder publisher(final GitHubWebhookSimpleUser publisher) {
        this.publisher = publisher;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder identifiers(final List<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder state(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder submission(final GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission submission) {
        this.submission = submission;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder vulnerabilities(final List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder cvssSeverities(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities) {
        this.cvssSeverities = cvssSeverities;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder cwes(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder cweIds(final List<String> cweIds) {
        this.cweIds = cweIds;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder credits(final List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit> credits) {
        this.credits = credits;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder creditsDetailed(final List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed> creditsDetailed) {
        this.creditsDetailed = creditsDetailed;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder collaboratingUsers(final List<GitHubWebhookSimpleUser> collaboratingUsers) {
        this.collaboratingUsers = collaboratingUsers;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder collaboratingTeams(final List<GitHubWebhookTeam> collaboratingTeams) {
        this.collaboratingTeams = collaboratingTeams;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryBuilder privateFork(final GitHubWebhookSimpleRepository privateFork) {
        this.privateFork = privateFork;
        return this;
    }

    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory build() {
        return new GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory(ghsaId, cveId, url, htmlUrl, summary, description, severity, author, publisher, identifiers, state, createdAt, updatedAt, publishedAt, closedAt, withdrawnAt, submission, vulnerabilities, cvssSeverities, cwes, cweIds, credits, creditsDetailed, collaboratingUsers, collaboratingTeams, privateFork);
    }
}
