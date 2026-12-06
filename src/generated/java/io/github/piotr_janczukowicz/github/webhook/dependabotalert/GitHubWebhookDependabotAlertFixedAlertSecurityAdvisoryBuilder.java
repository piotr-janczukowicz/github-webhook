package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder {

    private String ghsaId;
    private String cveId;
    private String summary;
    private String description;
    private List<GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability> vulnerabilities;
    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity severity;
    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification classification;
    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities;
    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss epss;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes;
    private List<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier> identifiers;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference> references;
    private Instant publishedAt;
    private Instant updatedAt;
    private Instant withdrawnAt;

    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder builder(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory from) {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder()
                .ghsaId(from.ghsaId())
                .cveId(from.cveId())
                .summary(from.summary())
                .description(from.description())
                .vulnerabilities(from.vulnerabilities())
                .severity(from.severity())
                .classification(from.classification())
                .cvssSeverities(from.cvssSeverities())
                .epss(from.epss())
                .cwes(from.cwes())
                .identifiers(from.identifiers())
                .references(from.references())
                .publishedAt(from.publishedAt())
                .updatedAt(from.updatedAt())
                .withdrawnAt(from.withdrawnAt());
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder vulnerabilities(final List<GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder severity(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder classification(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification classification) {
        this.classification = classification;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder cvssSeverities(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities) {
        this.cvssSeverities = cvssSeverities;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder epss(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss epss) {
        this.epss = epss;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder cwes(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder identifiers(final List<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder references(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference> references) {
        this.references = references;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory build() {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory(ghsaId, cveId, summary, description, vulnerabilities, severity, classification, cvssSeverities, epss, cwes, identifiers, references, publishedAt, updatedAt, withdrawnAt);
    }
}
