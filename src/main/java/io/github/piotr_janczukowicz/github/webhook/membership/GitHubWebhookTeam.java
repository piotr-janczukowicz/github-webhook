package io.github.piotr_janczukowicz.github.webhook.membership;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamPrivacy;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookTeam(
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
        @Nullable GitHubWebhookTeamNotificationSetting notificationSetting,
        @Nullable String repositoriesUrl,
        @Nullable String slug,
        @Nullable String url,
        @Nullable GitHubWebhookTeamType type,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId) {
    public GitHubWebhookTeam {
        requireNonNull(name, "name");
    }
}
