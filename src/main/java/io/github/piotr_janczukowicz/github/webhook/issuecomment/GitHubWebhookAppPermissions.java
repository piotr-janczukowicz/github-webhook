package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookAppPermissions(
        @Nullable GitHubWebhookAppPermissionsActions actions,
        @Nullable GitHubWebhookAppPermissionsActions administration,
        @Nullable GitHubWebhookAppPermissionsActions checks,
        @Nullable GitHubWebhookAppPermissionsActions contentReferences,
        @Nullable GitHubWebhookAppPermissionsActions contents,
        @Nullable GitHubWebhookAppPermissionsActions deployments,
        @Nullable GitHubWebhookAppPermissionsActions discussions,
        @Nullable GitHubWebhookAppPermissionsActions emails,
        @Nullable GitHubWebhookAppPermissionsActions environments,
        @Nullable GitHubWebhookAppPermissionsActions issues,
        @Nullable GitHubWebhookAppPermissionsActions keys,
        @Nullable GitHubWebhookAppPermissionsActions members,
        @Nullable GitHubWebhookAppPermissionsActions metadata,
        @Nullable GitHubWebhookAppPermissionsActions organizationAdministration,
        @Nullable GitHubWebhookAppPermissionsActions organizationHooks,
        @Nullable GitHubWebhookAppPermissionsActions organizationPackages,
        @Nullable GitHubWebhookAppPermissionsActions organizationPlan,
        @Nullable GitHubWebhookAppPermissionsActions organizationProjects,
        @Nullable GitHubWebhookAppPermissionsActions organizationSecrets,
        @Nullable GitHubWebhookAppPermissionsActions organizationSelfHostedRunners,
        @Nullable GitHubWebhookAppPermissionsActions organizationUserBlocking,
        @Nullable GitHubWebhookAppPermissionsActions packages,
        @Nullable GitHubWebhookAppPermissionsActions pages,
        @Nullable GitHubWebhookAppPermissionsActions pullRequests,
        @Nullable GitHubWebhookAppPermissionsActions repositoryHooks,
        @Nullable GitHubWebhookAppPermissionsActions repositoryProjects,
        @Nullable GitHubWebhookAppPermissionsActions secretScanningAlerts,
        @Nullable GitHubWebhookAppPermissionsActions secrets,
        @Nullable GitHubWebhookAppPermissionsActions securityEvents,
        @Nullable GitHubWebhookAppPermissionsActions securityScanningAlert,
        @Nullable GitHubWebhookAppPermissionsActions singleFile,
        @Nullable GitHubWebhookAppPermissionsActions statuses,
        @Nullable GitHubWebhookAppPermissionsActions teamDiscussions,
        @Nullable GitHubWebhookAppPermissionsActions vulnerabilityAlerts,
        @Nullable GitHubWebhookAppPermissionsActions workflows) {}
