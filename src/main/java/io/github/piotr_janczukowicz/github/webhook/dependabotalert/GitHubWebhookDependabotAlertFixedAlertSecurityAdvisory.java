package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory(
        String ghsaId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cveId,
        String summary,
        String description,
        List<GitHubWebhookDependabotAlertFixedAlertSecurityVulnerability> vulnerabilities,
        GitHubWebhookDependabotAlertFixedAlertSecurityAdvisorySeverity severity,
        @Nullable GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryClassification classification,
        @Nullable GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities,
        @Nullable GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss epss,
        List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes,
        List<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier> identifiers,
        List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference> references,
        Instant publishedAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant withdrawnAt) {
    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisory {
        requireNonNull(ghsaId, "ghsaId");
        requireNonNull(summary, "summary");
        requireNonNull(description, "description");
        requireNonNull(vulnerabilities, "vulnerabilities");
        requireNonNull(severity, "severity");
        requireNonNull(cwes, "cwes");
        requireNonNull(identifiers, "identifiers");
        requireNonNull(references, "references");
        requireNonNull(publishedAt, "publishedAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
