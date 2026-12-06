package io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeployment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.util.List;

@Generated
public final class GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder {

    private String environment;
    private String event;
    private String sha;
    private String ref;
    private String deploymentCallbackUrl;
    private GitHubWebhookDeployment deployment;
    private List<GitHubWebhookPullRequest> pullRequests;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder() {}

    public static GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder builder() {
        return new GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder();
    }

    public static GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder builder(final GitHubWebhookDeploymentProtectionRuleRequestedEvent from) {
        return new GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder()
                .environment(from.environment())
                .event(from.event())
                .sha(from.sha())
                .ref(from.ref())
                .deploymentCallbackUrl(from.deploymentCallbackUrl())
                .deployment(from.deployment())
                .pullRequests(from.pullRequests())
                .repository(from.repository())
                .organization(from.organization())
                .installation(from.installation())
                .sender(from.sender());
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder deploymentCallbackUrl(final String deploymentCallbackUrl) {
        this.deploymentCallbackUrl = deploymentCallbackUrl;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder pullRequests(final List<GitHubWebhookPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeploymentProtectionRuleRequestedEvent build() {
        return new GitHubWebhookDeploymentProtectionRuleRequestedEvent(environment, event, sha, ref, deploymentCallbackUrl, deployment, pullRequests, repository, organization, installation, sender);
    }
}
