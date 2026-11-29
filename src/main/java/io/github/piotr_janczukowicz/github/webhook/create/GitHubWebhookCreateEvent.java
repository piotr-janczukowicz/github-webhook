package io.github.piotr_janczukowicz.github.webhook.create;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCreateRefType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCreateEvent(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        String masterBranch,
        @Nullable GitHubWebhookOrganizationSimple organization,
        String pusherType,
        String ref,
        GitHubWebhookCreateRefType refType,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookEvent {
    public GitHubWebhookCreateEvent {
        requireNonNull(masterBranch, "masterBranch");
        requireNonNull(pusherType, "pusherType");
        requireNonNull(ref, "ref");
        requireNonNull(refType, "refType");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
    }
}
