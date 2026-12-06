package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubWebhookEnterprise(
        @Nullable String description,
        String htmlUrl,
        @Nullable String websiteUrl,
        long id,
        String nodeId,
        String name,
        String slug,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        String avatarUrl)
        implements GitHubWebhookIntegrationOwner {
    public GitHubWebhookEnterprise {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(avatarUrl, "avatarUrl");
    }
}
