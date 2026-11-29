package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory(
        String ghsaId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cveId,
        String url,
        String htmlUrl,
        String summary,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySeverity severity,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser publisher,
        List<GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryIdentifier> identifiers,
        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant publishedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant withdrawnAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisorySubmission submission,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryVulnerability> vulnerabilities,

        @Nullable GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCvssSeverities cvssSeverities,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe> cwes,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<String> cweIds,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCredit> credits,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed> creditsDetailed,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookSimpleUser> collaboratingUsers,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubWebhookTeam> collaboratingTeams,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleRepository privateFork) {
    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisory {
        requireNonNull(ghsaId, "ghsaId");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(summary, "summary");
        requireNonNull(identifiers, "identifiers");
        requireNonNull(state, "state");
    }
}
