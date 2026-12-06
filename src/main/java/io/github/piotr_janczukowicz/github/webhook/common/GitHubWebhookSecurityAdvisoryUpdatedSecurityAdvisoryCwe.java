package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe(String cweId, String name) {
    public GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe {
        requireNonNull(cweId, "cweId");
        requireNonNull(name, "name");
    }
}
