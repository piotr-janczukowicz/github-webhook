package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeploymentReviewApprovedApprover;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookRegistryPackagePublishedRegistryPackagePackageVersionRelease(
        @Nullable GitHubWebhookDeploymentReviewApprovedApprover author,

        @Nullable Instant createdAt,

        @Nullable Boolean draft,
        @Nullable String htmlUrl,
        @Nullable Long id,
        @Nullable String name,
        @Nullable Boolean prerelease,

        @Nullable Instant publishedAt,

        @Nullable String tagName,
        @Nullable String targetCommitish,
        @Nullable String url) {}
