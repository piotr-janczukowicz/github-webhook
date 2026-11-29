package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookDependabotAlertWithdrawnAlert(
        long id,
        String nodeId,
        int number,
        GitHubWebhookDependabotAlertWithdrawnAlertState state,
        GitHubWebhookDependabotAlertWithdrawnAlertDependency dependency,
        GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory securityAdvisory,
        String url,
        String htmlUrl,
        Instant createdAt,
        Instant withdrawnAt) {
    public GitHubWebhookDependabotAlertWithdrawnAlert {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(dependency, "dependency");
        requireNonNull(securityAdvisory, "securityAdvisory");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(withdrawnAt, "withdrawnAt");
    }
}
