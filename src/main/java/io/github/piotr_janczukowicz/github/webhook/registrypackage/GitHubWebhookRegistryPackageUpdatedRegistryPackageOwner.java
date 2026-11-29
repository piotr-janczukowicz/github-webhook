package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner(
        String avatarUrl,
        String eventsUrl,
        String followersUrl,
        String followingUrl,
        String gistsUrl,
        String gravatarId,
        String htmlUrl,
        long id,
        String login,
        String nodeId,
        String organizationsUrl,
        String receivedEventsUrl,
        String reposUrl,
        boolean siteAdmin,
        String starredUrl,
        String subscriptionsUrl,
        String type,
        String url,
        @Nullable String userViewType) {
    public GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner {
        requireNonNull(avatarUrl, "avatarUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(followersUrl, "followersUrl");
        requireNonNull(followingUrl, "followingUrl");
        requireNonNull(gistsUrl, "gistsUrl");
        requireNonNull(gravatarId, "gravatarId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(login, "login");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(organizationsUrl, "organizationsUrl");
        requireNonNull(receivedEventsUrl, "receivedEventsUrl");
        requireNonNull(reposUrl, "reposUrl");
        requireNonNull(starredUrl, "starredUrl");
        requireNonNull(subscriptionsUrl, "subscriptionsUrl");
        requireNonNull(type, "type");
        requireNonNull(url, "url");
    }
}
