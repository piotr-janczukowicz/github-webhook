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
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallationCreatedEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        GitHubWebhookInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        @Nullable List<GitHubWebhookInstallationCreatedRepository> repositories,
        @Nullable GitHubWebhookForkRepository repository,
        @Nullable GitHubWebhookUser requester,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookInstallationEvent {
    public GitHubWebhookInstallationCreatedEvent {
        requireNonNull(installation, "installation");
        requireNonNull(sender, "sender");
    }
}
