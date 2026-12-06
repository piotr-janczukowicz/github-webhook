package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder {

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
    private GitHubWebhookAppPermissionsOrganizationProjects organizationProjects;
    private GitHubWebhookAppPermissionsActions organizationSecrets;
    private GitHubWebhookAppPermissionsActions organizationSelfHostedRunners;
    private GitHubWebhookAppPermissionsActions organizationUserBlocking;
    private GitHubWebhookAppPermissionsActions packages;
    private GitHubWebhookAppPermissionsActions pages;
    private GitHubWebhookAppPermissionsActions pullRequests;
    private GitHubWebhookAppPermissionsActions repositoryHooks;
    private GitHubWebhookAppPermissionsOrganizationProjects repositoryProjects;
    private GitHubWebhookAppPermissionsActions secretScanningAlerts;
    private GitHubWebhookAppPermissionsActions secrets;
    private GitHubWebhookAppPermissionsActions securityEvents;
    private GitHubWebhookAppPermissionsActions securityScanningAlert;
    private GitHubWebhookAppPermissionsActions singleFile;
    private GitHubWebhookAppPermissionsActions statuses;
    private GitHubWebhookAppPermissionsActions vulnerabilityAlerts;
    private GitHubWebhookAppPermissionsActions workflows;

    private GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder() {}

    public static GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder builder() {
        return new GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder();
    }

    public static GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder builder(final GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissions from) {
        return new GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder()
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
                .vulnerabilityAlerts(from.vulnerabilityAlerts())
                .workflows(from.workflows());
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder actions(final GitHubWebhookAppPermissionsActions actions) {
        this.actions = actions;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder administration(final GitHubWebhookAppPermissionsActions administration) {
        this.administration = administration;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder checks(final GitHubWebhookAppPermissionsActions checks) {
        this.checks = checks;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder contentReferences(final GitHubWebhookAppPermissionsActions contentReferences) {
        this.contentReferences = contentReferences;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder contents(final GitHubWebhookAppPermissionsActions contents) {
        this.contents = contents;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder deployments(final GitHubWebhookAppPermissionsActions deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder discussions(final GitHubWebhookAppPermissionsActions discussions) {
        this.discussions = discussions;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder emails(final GitHubWebhookAppPermissionsActions emails) {
        this.emails = emails;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder environments(final GitHubWebhookAppPermissionsActions environments) {
        this.environments = environments;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder issues(final GitHubWebhookAppPermissionsActions issues) {
        this.issues = issues;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder keys(final GitHubWebhookAppPermissionsActions keys) {
        this.keys = keys;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder members(final GitHubWebhookAppPermissionsActions members) {
        this.members = members;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder metadata(final GitHubWebhookAppPermissionsActions metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationAdministration(final GitHubWebhookAppPermissionsActions organizationAdministration) {
        this.organizationAdministration = organizationAdministration;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationHooks(final GitHubWebhookAppPermissionsActions organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationPackages(final GitHubWebhookAppPermissionsActions organizationPackages) {
        this.organizationPackages = organizationPackages;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationPlan(final GitHubWebhookAppPermissionsActions organizationPlan) {
        this.organizationPlan = organizationPlan;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationProjects(final GitHubWebhookAppPermissionsOrganizationProjects organizationProjects) {
        this.organizationProjects = organizationProjects;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationSecrets(final GitHubWebhookAppPermissionsActions organizationSecrets) {
        this.organizationSecrets = organizationSecrets;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationSelfHostedRunners(final GitHubWebhookAppPermissionsActions organizationSelfHostedRunners) {
        this.organizationSelfHostedRunners = organizationSelfHostedRunners;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder organizationUserBlocking(final GitHubWebhookAppPermissionsActions organizationUserBlocking) {
        this.organizationUserBlocking = organizationUserBlocking;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder packages(final GitHubWebhookAppPermissionsActions packages) {
        this.packages = packages;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder pages(final GitHubWebhookAppPermissionsActions pages) {
        this.pages = pages;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder pullRequests(final GitHubWebhookAppPermissionsActions pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder repositoryHooks(final GitHubWebhookAppPermissionsActions repositoryHooks) {
        this.repositoryHooks = repositoryHooks;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder repositoryProjects(final GitHubWebhookAppPermissionsOrganizationProjects repositoryProjects) {
        this.repositoryProjects = repositoryProjects;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder secretScanningAlerts(final GitHubWebhookAppPermissionsActions secretScanningAlerts) {
        this.secretScanningAlerts = secretScanningAlerts;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder secrets(final GitHubWebhookAppPermissionsActions secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder securityEvents(final GitHubWebhookAppPermissionsActions securityEvents) {
        this.securityEvents = securityEvents;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder securityScanningAlert(final GitHubWebhookAppPermissionsActions securityScanningAlert) {
        this.securityScanningAlert = securityScanningAlert;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder singleFile(final GitHubWebhookAppPermissionsActions singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder statuses(final GitHubWebhookAppPermissionsActions statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder vulnerabilityAlerts(final GitHubWebhookAppPermissionsActions vulnerabilityAlerts) {
        this.vulnerabilityAlerts = vulnerabilityAlerts;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissionsBuilder workflows(final GitHubWebhookAppPermissionsActions workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissions build() {
        return new GitHubWebhookIssuesReopenedIssuePerformedViaGithubAppPermissions(actions, administration, checks, contentReferences, contents, deployments, discussions, emails, environments, issues, keys, members, metadata, organizationAdministration, organizationHooks, organizationPackages, organizationPlan, organizationProjects, organizationSecrets, organizationSelfHostedRunners, organizationUserBlocking, packages, pages, pullRequests, repositoryHooks, repositoryProjects, secretScanningAlerts, secrets, securityEvents, securityScanningAlert, singleFile, statuses, vulnerabilityAlerts, workflows);
    }
}
