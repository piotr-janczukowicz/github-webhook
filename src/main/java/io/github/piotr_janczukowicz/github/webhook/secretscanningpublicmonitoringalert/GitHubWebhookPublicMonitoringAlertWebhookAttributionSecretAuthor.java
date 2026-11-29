package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookPublicMonitoringAlertWebhookAttributionSecretAuthor(
        @Nullable String name,
        @Nullable String email,
        @Nullable String login,
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String avatarUrl,
        @Nullable String gravatarId,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String followersUrl,
        @Nullable String followingUrl,
        @Nullable String gistsUrl,
        @Nullable String starredUrl,
        @Nullable String subscriptionsUrl,
        @Nullable String organizationsUrl,
        @Nullable String reposUrl,
        @Nullable String eventsUrl,
        @Nullable String receivedEventsUrl,
        @Nullable String type,
        @Nullable Boolean siteAdmin,

        @Nullable Instant starredAt,

        @Nullable String userViewType) {}
