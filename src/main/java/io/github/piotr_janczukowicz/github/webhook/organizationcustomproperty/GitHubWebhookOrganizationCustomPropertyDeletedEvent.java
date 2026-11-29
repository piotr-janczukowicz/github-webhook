package io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyDeletedDefinition;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
@RecordBuilder
public record GitHubWebhookOrganizationCustomPropertyDeletedEvent(
        GitHubWebhookCustomPropertyDeletedDefinition definition,
        GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookSimpleUser sender)
        implements GitHubWebhookOrganizationCustomPropertyEvent {
    public GitHubWebhookOrganizationCustomPropertyDeletedEvent {
        requireNonNull(definition, "definition");
        requireNonNull(enterprise, "enterprise");
    }
}
