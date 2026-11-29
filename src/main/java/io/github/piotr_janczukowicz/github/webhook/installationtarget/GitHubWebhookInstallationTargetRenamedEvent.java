package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallationTargetRenamedEvent(
        GitHubWebhookInstallationTargetRenamedAccount account,
        GitHubWebhookInstallationTargetRenamedChanges changes,
        @Nullable GitHubWebhookEnterprise enterprise,
        GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookForkRepository repository,
        @Nullable GitHubWebhookSimpleUser sender,
        String targetType)
        implements GitHubWebhookInstallationTargetEvent {
    public GitHubWebhookInstallationTargetRenamedEvent {
        requireNonNull(account, "account");
        requireNonNull(changes, "changes");
        requireNonNull(installation, "installation");
        requireNonNull(targetType, "targetType");
    }
}
