package io.github.piotr_janczukowicz.github.webhook.checksuite;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationProjects;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsProfile;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions(
        @Nullable GitHubWebhookAppPermissionsActions actions,
        @Nullable GitHubWebhookAppPermissionsActions administration,
        @Nullable GitHubWebhookAppPermissionsActions artifactMetadata,
        @Nullable GitHubWebhookAppPermissionsActions attestations,
        @Nullable GitHubWebhookAppPermissionsActions checks,
        @Nullable GitHubWebhookAppPermissionsActions codeQuality,
        @Nullable GitHubWebhookAppPermissionsActions contentReferences,
        @Nullable GitHubWebhookAppPermissionsActions contents,
        @Nullable GitHubWebhookAppPermissionsProfile copilotRequests,
        @Nullable GitHubWebhookAppPermissionsActions deployments,
        @Nullable GitHubWebhookAppPermissionsActions discussions,
        @Nullable GitHubWebhookAppPermissionsActions drives,
        @Nullable GitHubWebhookAppPermissionsActions emails,
        @Nullable GitHubWebhookAppPermissionsActions environments,
        @Nullable GitHubWebhookAppPermissionsActions issues,
        @Nullable GitHubWebhookAppPermissionsActions keys,
        @Nullable GitHubWebhookAppPermissionsActions members,
        @Nullable GitHubWebhookAppPermissionsActions mergeQueues,
        @Nullable GitHubWebhookAppPermissionsActions metadata,
        @Nullable GitHubWebhookAppPermissionsActions models,
        @Nullable GitHubWebhookAppPermissionsActions organizationAdministration,
        @Nullable GitHubWebhookAppPermissionsActions organizationHooks,
        @Nullable GitHubWebhookAppPermissionsActions organizationPackages,
        @Nullable GitHubWebhookAppPermissionsActions organizationPlan,
        @Nullable GitHubWebhookAppPermissionsOrganizationProjects organizationProjects,
        @Nullable GitHubWebhookAppPermissionsActions organizationSecrets,
        @Nullable GitHubWebhookAppPermissionsActions organizationSelfHostedRunners,
        @Nullable GitHubWebhookAppPermissionsActions organizationUserBlocking,
        @Nullable GitHubWebhookAppPermissionsActions packages,
        @Nullable GitHubWebhookAppPermissionsActions pages,
        @Nullable GitHubWebhookAppPermissionsActions pullRequests,
        @Nullable GitHubWebhookAppPermissionsActions repositoryHooks,
        @Nullable GitHubWebhookAppPermissionsOrganizationProjects repositoryProjects,
        @Nullable GitHubWebhookAppPermissionsActions secretScanningAlerts,
        @Nullable GitHubWebhookAppPermissionsActions secrets,
        @Nullable GitHubWebhookAppPermissionsActions securityEvents,
        @Nullable GitHubWebhookAppPermissionsActions securityScanningAlert,
        @Nullable GitHubWebhookAppPermissionsActions singleFile,
        @Nullable GitHubWebhookAppPermissionsActions statuses,
        @Nullable GitHubWebhookAppPermissionsActions vulnerabilityAlerts,
        @Nullable GitHubWebhookAppPermissionsActions workflows) {}
