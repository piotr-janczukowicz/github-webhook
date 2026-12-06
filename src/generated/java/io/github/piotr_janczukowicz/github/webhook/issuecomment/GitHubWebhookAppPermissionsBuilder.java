package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;

@Generated
public final class GitHubWebhookAppPermissionsBuilder {

    private GitHubWebhookAppPermissionsActions actions;
    private GitHubWebhookAppPermissionsActions administration;
    private GitHubWebhookAppPermissionsActions checks;
    private GitHubWebhookAppPermissionsActions contentReferences;
    private GitHubWebhookAppPermissionsActions contents;
    private GitHubWebhookAppPermissionsActions deployments;
    private GitHubWebhookAppPermissionsActions discussions;
    private GitHubWebhookAppPermissionsActions emails;
    private GitHubWebhookAppPermissionsActions environments;
    private GitHubWebhookAppPermissionsActions issues;
    private GitHubWebhookAppPermissionsActions keys;
    private GitHubWebhookAppPermissionsActions members;
    private GitHubWebhookAppPermissionsActions metadata;
    private GitHubWebhookAppPermissionsActions organizationAdministration;
    private GitHubWebhookAppPermissionsActions organizationHooks;
    private GitHubWebhookAppPermissionsActions organizationPackages;
    private GitHubWebhookAppPermissionsActions organizationPlan;
    private GitHubWebhookAppPermissionsActions organizationProjects;
    private GitHubWebhookAppPermissionsActions organizationSecrets;
    private GitHubWebhookAppPermissionsActions organizationSelfHostedRunners;
    private GitHubWebhookAppPermissionsActions organizationUserBlocking;
    private GitHubWebhookAppPermissionsActions packages;
    private GitHubWebhookAppPermissionsActions pages;
    private GitHubWebhookAppPermissionsActions pullRequests;
    private GitHubWebhookAppPermissionsActions repositoryHooks;
    private GitHubWebhookAppPermissionsActions repositoryProjects;
    private GitHubWebhookAppPermissionsActions secretScanningAlerts;
    private GitHubWebhookAppPermissionsActions secrets;
    private GitHubWebhookAppPermissionsActions securityEvents;
    private GitHubWebhookAppPermissionsActions securityScanningAlert;
    private GitHubWebhookAppPermissionsActions singleFile;
    private GitHubWebhookAppPermissionsActions statuses;
    private GitHubWebhookAppPermissionsActions teamDiscussions;
    private GitHubWebhookAppPermissionsActions vulnerabilityAlerts;
    private GitHubWebhookAppPermissionsActions workflows;

    private GitHubWebhookAppPermissionsBuilder() {}

    public static GitHubWebhookAppPermissionsBuilder builder() {
        return new GitHubWebhookAppPermissionsBuilder();
    }

    public static GitHubWebhookAppPermissionsBuilder builder(final GitHubWebhookAppPermissions from) {
        return new GitHubWebhookAppPermissionsBuilder()
                .actions(from.actions())
                .administration(from.administration())
                .checks(from.checks())
                .contentReferences(from.contentReferences())
                .contents(from.contents())
                .deployments(from.deployments())
                .discussions(from.discussions())
                .emails(from.emails())
                .environments(from.environments())
                .issues(from.issues())
                .keys(from.keys())
                .members(from.members())
                .metadata(from.metadata())
                .organizationAdministration(from.organizationAdministration())
                .organizationHooks(from.organizationHooks())
                .organizationPackages(from.organizationPackages())
                .organizationPlan(from.organizationPlan())
                .organizationProjects(from.organizationProjects())
                .organizationSecrets(from.organizationSecrets())
                .organizationSelfHostedRunners(from.organizationSelfHostedRunners())
                .organizationUserBlocking(from.organizationUserBlocking())
                .packages(from.packages())
                .pages(from.pages())
                .pullRequests(from.pullRequests())
                .repositoryHooks(from.repositoryHooks())
                .repositoryProjects(from.repositoryProjects())
                .secretScanningAlerts(from.secretScanningAlerts())
                .secrets(from.secrets())
                .securityEvents(from.securityEvents())
                .securityScanningAlert(from.securityScanningAlert())
                .singleFile(from.singleFile())
                .statuses(from.statuses())
                .teamDiscussions(from.teamDiscussions())
                .vulnerabilityAlerts(from.vulnerabilityAlerts())
                .workflows(from.workflows());
    }

    public GitHubWebhookAppPermissionsBuilder actions(final GitHubWebhookAppPermissionsActions actions) {
        this.actions = actions;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder administration(final GitHubWebhookAppPermissionsActions administration) {
        this.administration = administration;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder checks(final GitHubWebhookAppPermissionsActions checks) {
        this.checks = checks;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder contentReferences(final GitHubWebhookAppPermissionsActions contentReferences) {
        this.contentReferences = contentReferences;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder contents(final GitHubWebhookAppPermissionsActions contents) {
        this.contents = contents;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder deployments(final GitHubWebhookAppPermissionsActions deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder discussions(final GitHubWebhookAppPermissionsActions discussions) {
        this.discussions = discussions;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder emails(final GitHubWebhookAppPermissionsActions emails) {
        this.emails = emails;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder environments(final GitHubWebhookAppPermissionsActions environments) {
        this.environments = environments;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder issues(final GitHubWebhookAppPermissionsActions issues) {
        this.issues = issues;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder keys(final GitHubWebhookAppPermissionsActions keys) {
        this.keys = keys;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder members(final GitHubWebhookAppPermissionsActions members) {
        this.members = members;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder metadata(final GitHubWebhookAppPermissionsActions metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationAdministration(final GitHubWebhookAppPermissionsActions organizationAdministration) {
        this.organizationAdministration = organizationAdministration;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationHooks(final GitHubWebhookAppPermissionsActions organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationPackages(final GitHubWebhookAppPermissionsActions organizationPackages) {
        this.organizationPackages = organizationPackages;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationPlan(final GitHubWebhookAppPermissionsActions organizationPlan) {
        this.organizationPlan = organizationPlan;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationProjects(final GitHubWebhookAppPermissionsActions organizationProjects) {
        this.organizationProjects = organizationProjects;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationSecrets(final GitHubWebhookAppPermissionsActions organizationSecrets) {
        this.organizationSecrets = organizationSecrets;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationSelfHostedRunners(final GitHubWebhookAppPermissionsActions organizationSelfHostedRunners) {
        this.organizationSelfHostedRunners = organizationSelfHostedRunners;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationUserBlocking(final GitHubWebhookAppPermissionsActions organizationUserBlocking) {
        this.organizationUserBlocking = organizationUserBlocking;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder packages(final GitHubWebhookAppPermissionsActions packages) {
        this.packages = packages;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder pages(final GitHubWebhookAppPermissionsActions pages) {
        this.pages = pages;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder pullRequests(final GitHubWebhookAppPermissionsActions pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder repositoryHooks(final GitHubWebhookAppPermissionsActions repositoryHooks) {
        this.repositoryHooks = repositoryHooks;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder repositoryProjects(final GitHubWebhookAppPermissionsActions repositoryProjects) {
        this.repositoryProjects = repositoryProjects;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder secretScanningAlerts(final GitHubWebhookAppPermissionsActions secretScanningAlerts) {
        this.secretScanningAlerts = secretScanningAlerts;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder secrets(final GitHubWebhookAppPermissionsActions secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder securityEvents(final GitHubWebhookAppPermissionsActions securityEvents) {
        this.securityEvents = securityEvents;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder securityScanningAlert(final GitHubWebhookAppPermissionsActions securityScanningAlert) {
        this.securityScanningAlert = securityScanningAlert;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder singleFile(final GitHubWebhookAppPermissionsActions singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder statuses(final GitHubWebhookAppPermissionsActions statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder teamDiscussions(final GitHubWebhookAppPermissionsActions teamDiscussions) {
        this.teamDiscussions = teamDiscussions;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder vulnerabilityAlerts(final GitHubWebhookAppPermissionsActions vulnerabilityAlerts) {
        this.vulnerabilityAlerts = vulnerabilityAlerts;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder workflows(final GitHubWebhookAppPermissionsActions workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWebhookAppPermissions build() {
        return new GitHubWebhookAppPermissions(actions, administration, checks, contentReferences, contents, deployments, discussions, emails, environments, issues, keys, members, metadata, organizationAdministration, organizationHooks, organizationPackages, organizationPlan, organizationProjects, organizationSecrets, organizationSelfHostedRunners, organizationUserBlocking, packages, pages, pullRequests, repositoryHooks, repositoryProjects, secretScanningAlerts, secrets, securityEvents, securityScanningAlert, singleFile, statuses, teamDiscussions, vulnerabilityAlerts, workflows);
    }
}
