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
public record GitHubWebhookTeamParent(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String htmlUrl,
        long id,
        String membersUrl,
        String name,
        String nodeId,
        String permission,
        GitHubWebhookTeamPrivacy privacy,
        GitHubWebhookTeamNotificationSetting notificationSetting,
        String repositoriesUrl,
        String slug,
        String url,
        GitHubWebhookTeamType type,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId) {
    public GitHubWebhookTeamParent {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(permission, "permission");
        requireNonNull(privacy, "privacy");
        requireNonNull(notificationSetting, "notificationSetting");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(slug, "slug");
        requireNonNull(url, "url");
        requireNonNull(type, "type");
    }
}
