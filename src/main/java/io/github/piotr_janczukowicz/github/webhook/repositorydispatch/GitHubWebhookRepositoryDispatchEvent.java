package io.github.piotr_janczukowicz.github.webhook.repositorydispatch;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryDispatchEvent(
        String action,
        String branch,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> clientPayload,
        @Nullable GitHubWebhookEnterprise enterprise,
        GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookEvent {
    public GitHubWebhookRepositoryDispatchEvent {
        requireNonNull(action, "action");
        requireNonNull(branch, "branch");
        requireNonNull(installation, "installation");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
    }
}
