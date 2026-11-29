package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory(
        @Nullable GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities,
        List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes,
        String description,
        String ghsaId,
        List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryIdentifier> identifiers,

        Instant publishedAt,

        List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryReference> references,
        String severity,
        String summary,

        Instant updatedAt,

        List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryVulnerability> vulnerabilities,

        Instant withdrawnAt) {
    public GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory {
        requireNonNull(cwes, "cwes");
        requireNonNull(description, "description");
        requireNonNull(ghsaId, "ghsaId");
        requireNonNull(identifiers, "identifiers");
        requireNonNull(publishedAt, "publishedAt");
        requireNonNull(references, "references");
        requireNonNull(severity, "severity");
        requireNonNull(summary, "summary");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(vulnerabilities, "vulnerabilities");
        requireNonNull(withdrawnAt, "withdrawnAt");
    }
}
