package io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeployment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDeploymentProtectionRuleRequestedEvent(
        @Nullable String environment,
        @Nullable String event,
        @Nullable String sha,
        @Nullable String ref,
        @Nullable String deploymentCallbackUrl,
        @Nullable GitHubWebhookDeployment deployment,
        @Nullable List<GitHubWebhookPullRequest> pullRequests,
        @Nullable GitHubWebhookForkRepository repository,
        @Nullable GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookSimpleInstallation installation,
        @Nullable GitHubWebhookSimpleUser sender)
        implements GitHubWebhookDeploymentProtectionRuleEvent {}
