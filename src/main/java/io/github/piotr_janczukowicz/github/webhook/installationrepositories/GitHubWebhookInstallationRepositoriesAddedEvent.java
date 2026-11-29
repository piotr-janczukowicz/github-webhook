package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationRepositorySelection;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallationRepositoriesAddedEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        GitHubWebhookInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        List<GitHubWebhookInstallationCreatedRepository> repositoriesAdded,
        List<GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved> repositoriesRemoved,
        @Nullable GitHubWebhookForkRepository repository,
        GitHubWebhookInstallationRepositorySelection repositorySelection,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser requester,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookInstallationRepositoriesEvent {
    public GitHubWebhookInstallationRepositoriesAddedEvent {
        requireNonNull(installation, "installation");
        requireNonNull(repositoriesAdded, "repositoriesAdded");
        requireNonNull(repositoriesRemoved, "repositoriesRemoved");
        requireNonNull(repositorySelection, "repositorySelection");
        requireNonNull(sender, "sender");
    }
}
