package io.github.piotr_janczukowicz.github.webhook.packageevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPackagePublishedPackagePackageVersionRelease(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser author,

        Instant createdAt,

        boolean draft,
        String htmlUrl,
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        boolean prerelease,

        Instant publishedAt,

        String tagName,
        String targetCommitish,
        String url) {
    public GitHubWebhookPackagePublishedPackagePackageVersionRelease {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(publishedAt, "publishedAt");
        requireNonNull(tagName, "tagName");
        requireNonNull(targetCommitish, "targetCommitish");
        requireNonNull(url, "url");
    }
}
