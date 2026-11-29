package io.github.piotr_janczukowicz.github.webhook.workflowdispatch;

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
public record GitHubWebhookWorkflowDispatchEvent(
        @Nullable GitHubWebhookEnterprise enterprise,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> inputs,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        String ref,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender,
        String workflow)
        implements GitHubWebhookEvent {
    public GitHubWebhookWorkflowDispatchEvent {
        requireNonNull(ref, "ref");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
        requireNonNull(workflow, "workflow");
    }
}
