package io.github.piotr_janczukowicz.github.webhook.push;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookEvent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCommitter;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPushEvent(
        String after,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String baseRef,
        String before,
        List<GitHubWebhookCommit> commits,
        String compare,
        boolean created,
        boolean deleted,
        @Nullable GitHubWebhookEnterprise enterprise,
        boolean forced,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookCommit headCommit,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookOrganizationSimple organization,
        GitHubWebhookCommitter pusher,
        String ref,
        GitHubWebhookRepository repository,
        @Nullable GitHubWebhookSimpleUser sender)
        implements GitHubWebhookEvent {
    public GitHubWebhookPushEvent {
        requireNonNull(after, "after");
        requireNonNull(before, "before");
        requireNonNull(commits, "commits");
        requireNonNull(compare, "compare");
        requireNonNull(pusher, "pusher");
        requireNonNull(ref, "ref");
        requireNonNull(repository, "repository");
    }
}
