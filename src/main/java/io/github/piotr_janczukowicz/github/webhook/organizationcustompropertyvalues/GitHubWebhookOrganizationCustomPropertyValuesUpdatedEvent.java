package io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
@RecordBuilder
public record GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent(
        GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookSimpleUser sender,
        List<GitHubWebhookCustomPropertyValue> newPropertyValues,
        List<GitHubWebhookCustomPropertyValue> oldPropertyValues)
        implements GitHubWebhookOrganizationCustomPropertyValuesEvent {
    public GitHubWebhookOrganizationCustomPropertyValuesUpdatedEvent {
        requireNonNull(enterprise, "enterprise");
        requireNonNull(organization, "organization");
        requireNonNull(newPropertyValues, "newPropertyValues");
        requireNonNull(oldPropertyValues, "oldPropertyValues");
    }
}
