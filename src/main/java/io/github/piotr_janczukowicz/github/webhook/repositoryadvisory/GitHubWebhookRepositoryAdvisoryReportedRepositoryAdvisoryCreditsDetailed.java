package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed(
        GitHubWebhookSimpleUser user,
        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditType type,
        GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailedState state) {
    public GitHubWebhookRepositoryAdvisoryReportedRepositoryAdvisoryCreditsDetailed {
        requireNonNull(user, "user");
        requireNonNull(type, "type");
        requireNonNull(state, "state");
    }
}
