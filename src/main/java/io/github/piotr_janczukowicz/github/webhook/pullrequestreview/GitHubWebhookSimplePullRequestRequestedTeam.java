package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamParent;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSimplePullRequestRequestedTeam(
        @Nullable Boolean deleted,
        @Nullable String description,
        @Nullable String htmlUrl,
        long id,
        @Nullable String membersUrl,
        String name,
        @Nullable String nodeId,
        @Nullable GitHubWebhookTeamParent parent,
        @Nullable String permission,
        @Nullable GitHubWebhookTeamPrivacy privacy,
        @Nullable String repositoriesUrl,
        @Nullable String slug,
        @Nullable String url) {
    public GitHubWebhookSimplePullRequestRequestedTeam {
        requireNonNull(name, "name");
    }
}
