package io.github.piotr_janczukowicz.github.webhook.organization;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookMembership(
        String organizationUrl,
        String role,
        @Nullable Boolean directMembership,
        @Nullable List<String> enterpriseTeamsProvidingIndirectMembership,
        String state,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user) {
    public GitHubWebhookMembership {
        requireNonNull(organizationUrl, "organizationUrl");
        requireNonNull(role, "role");
        requireNonNull(state, "state");
        requireNonNull(url, "url");
    }
}
