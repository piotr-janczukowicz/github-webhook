package io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCustomPropertyValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCustomPropertyValuesUpdatedEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookForkRepository repository,
        GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookSimpleUser sender,
        List<GitHubWebhookCustomPropertyValue> newPropertyValues,
        List<GitHubWebhookCustomPropertyValue> oldPropertyValues)
        implements GitHubWebhookCustomPropertyValuesEvent {
    public GitHubWebhookCustomPropertyValuesUpdatedEvent {
        requireNonNull(repository, "repository");
        requireNonNull(organization, "organization");
        requireNonNull(newPropertyValues, "newPropertyValues");
        requireNonNull(oldPropertyValues, "oldPropertyValues");
    }
}
