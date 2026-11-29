package io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookTeam(
        long id,
        String nodeId,
        String name,
        String slug,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable String privacy,
        @Nullable String notificationSetting,
        String permission,
        @Nullable GitHubWebhookTeamPermissions permissions,
        String url,
        String htmlUrl,
        String membersUrl,
        String repositoriesUrl,
        GitHubWebhookTeamType type,
        @Nullable GitHubWebhookTeamAccessSource accessSource,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookTeamSimple parent) {
    public GitHubWebhookTeam {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(permission, "permission");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(type, "type");
    }
}
