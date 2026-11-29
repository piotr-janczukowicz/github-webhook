package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRepositoryRuleset(
        long id,
        String name,
        @Nullable GitHubWebhookRepositoryRulesetTarget target,
        @Nullable GitHubWebhookRepositoryRulesetSourceType sourceType,
        String source,
        GitHubWebhookRepositoryRulesetEnforcement enforcement,
        @Nullable List<GitHubWebhookRepositoryRulesetBypassActor> bypassActors,
        @Nullable GitHubWebhookRepositoryRulesetCurrentUserCanBypass currentUserCanBypass,
        @Nullable String nodeId,
        @JsonProperty("_links") @Nullable GitHubWebhookRepositoryRulesetLinks links,
        @Nullable GitHubWebhookRepositoryRulesetConditions conditions,
        @Nullable List<GitHubWebhookRepositoryRulesetRule> rules,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {
    public GitHubWebhookRepositoryRuleset {
        requireNonNull(name, "name");
        requireNonNull(source, "source");
        requireNonNull(enforcement, "enforcement");
    }
}
