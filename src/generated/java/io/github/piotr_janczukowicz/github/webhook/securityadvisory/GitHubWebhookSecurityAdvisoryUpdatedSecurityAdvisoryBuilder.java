package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder {

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes;
    private String description;
    private String ghsaId;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier> identifiers;
    private Instant publishedAt;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference> references;
    private String severity;
    private String summary;
    private Instant updatedAt;
    private List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability> vulnerabilities;
    private Instant withdrawnAt;

    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder() {}

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder builder(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory from) {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder()
                .cvssSeverities(from.cvssSeverities())
                .cwes(from.cwes())
                .description(from.description())
                .ghsaId(from.ghsaId())
                .identifiers(from.identifiers())
                .publishedAt(from.publishedAt())
                .references(from.references())
                .severity(from.severity())
                .summary(from.summary())
                .updatedAt(from.updatedAt())
                .vulnerabilities(from.vulnerabilities())
                .withdrawnAt(from.withdrawnAt());
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder cvssSeverities(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities) {
        this.cvssSeverities = cvssSeverities;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder cwes(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder identifiers(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder references(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference> references) {
        this.references = references;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder vulnerabilities(final List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory build() {
        return new GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory(cvssSeverities, cwes, description, ghsaId, identifiers, publishedAt, references, severity, summary, updatedAt, vulnerabilities, withdrawnAt);
    }
}
