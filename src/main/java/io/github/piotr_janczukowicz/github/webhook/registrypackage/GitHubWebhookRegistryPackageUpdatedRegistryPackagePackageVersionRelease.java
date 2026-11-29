package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease(
        GitHubWebhookRegistryPackageUpdatedRegistryPackageOwner author,

        Instant createdAt,

        boolean draft,
        String htmlUrl,
        long id,
        String name,
        boolean prerelease,

        Instant publishedAt,

        String tagName,
        String targetCommitish,
        String url) {
    public GitHubWebhookRegistryPackageUpdatedRegistryPackagePackageVersionRelease {
        requireNonNull(author, "author");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(publishedAt, "publishedAt");
        requireNonNull(tagName, "tagName");
        requireNonNull(targetCommitish, "targetCommitish");
        requireNonNull(url, "url");
    }
}
