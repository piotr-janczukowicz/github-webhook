package io.github.piotr_janczukowicz.github.webhook.installation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallationNewPermissionsAcceptedEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        GitHubWebhookInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        @Nullable List<GitHubWebhookInstallationCreatedRepository> repositories,
        @Nullable GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookInstallationEvent {
    public GitHubWebhookInstallationNewPermissionsAcceptedEvent {
        requireNonNull(installation, "installation");
        requireNonNull(sender, "sender");
    }
}
