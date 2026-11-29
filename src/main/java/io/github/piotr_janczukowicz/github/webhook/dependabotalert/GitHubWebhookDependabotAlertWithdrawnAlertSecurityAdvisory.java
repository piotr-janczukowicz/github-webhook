package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory(
        String ghsaId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cveId) {
    public GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory {
        requireNonNull(ghsaId, "ghsaId");
    }
}
