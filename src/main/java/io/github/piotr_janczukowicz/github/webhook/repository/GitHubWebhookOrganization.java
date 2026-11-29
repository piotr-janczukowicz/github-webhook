package io.github.piotr_janczukowicz.github.webhook.repository;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookOrganization(
        String avatarUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String eventsUrl,
        String hooksUrl,
        @Nullable String htmlUrl,
        long id,
        String issuesUrl,
        String login,
        String membersUrl,
        String nodeId,
        String publicMembersUrl,
        String reposUrl,
        String url) {
    public GitHubWebhookOrganization {
        requireNonNull(avatarUrl, "avatarUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(hooksUrl, "hooksUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(login, "login");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(publicMembersUrl, "publicMembersUrl");
        requireNonNull(reposUrl, "reposUrl");
        requireNonNull(url, "url");
    }
}
