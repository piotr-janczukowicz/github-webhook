package io.github.piotr_janczukowicz.github.webhook.status;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookStatusEvent(
        @Nullable String avatarUrl,
        List<GitHubWebhookStatusBranch> branches,
        GitHubWebhookStatusCommit commit,
        String context,

        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable GitHubWebhookEnterprise enterprise,
        long id,
        @Nullable GitHubWebhookSimpleInstallation installation,
        String name,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender,
        String sha,
        GitHubWebhookStatusState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String targetUrl,

        Instant updatedAt)
        implements GitHubWebhookEvent {
    public GitHubWebhookStatusEvent {
        requireNonNull(branches, "branches");
        requireNonNull(commit, "commit");
        requireNonNull(context, "context");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(name, "name");
        requireNonNull(repository, "repository");
        requireNonNull(sender, "sender");
        requireNonNull(sha, "sha");
        requireNonNull(state, "state");
        requireNonNull(updatedAt, "updatedAt");
    }
}
