package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPersonalAccessTokenRequestDeniedEvent(
        GitHubWebhookPersonalAccessTokenRequest personalAccessTokenRequest,
        GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookEnterprise enterprise,
        GitHubWebhookSimpleUser sender,
        GitHubWebhookSimpleInstallation installation)
        implements GitHubWebhookPersonalAccessTokenRequestEvent {
    public GitHubWebhookPersonalAccessTokenRequestDeniedEvent {
        requireNonNull(personalAccessTokenRequest, "personalAccessTokenRequest");
        requireNonNull(organization, "organization");
        requireNonNull(sender, "sender");
        requireNonNull(installation, "installation");
    }
}
