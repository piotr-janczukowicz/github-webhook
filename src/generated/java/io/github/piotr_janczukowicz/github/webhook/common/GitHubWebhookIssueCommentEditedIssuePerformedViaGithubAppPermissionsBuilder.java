package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder {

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
    private GitHubWebhookAppPermissionsActions repositoryProjects;
    private GitHubWebhookAppPermissionsActions secretScanningAlerts;
    private GitHubWebhookAppPermissionsActions secrets;
    private GitHubWebhookAppPermissionsActions securityEvents;
    private GitHubWebhookAppPermissionsActions securityScanningAlert;
    private GitHubWebhookAppPermissionsActions singleFile;
    private GitHubWebhookAppPermissionsActions statuses;
    private GitHubWebhookAppPermissionsActions vulnerabilityAlerts;
    private GitHubWebhookAppPermissionsActions workflows;

    private GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder() {}

    public static GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder builder() {
        return new GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder();
    }

    public static GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder builder(final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions from) {
        return new GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder()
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

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder actions(final GitHubWebhookAppPermissionsActions actions) {
        this.actions = actions;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder administration(final GitHubWebhookAppPermissionsActions administration) {
        this.administration = administration;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder checks(final GitHubWebhookAppPermissionsActions checks) {
        this.checks = checks;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder contentReferences(final GitHubWebhookAppPermissionsActions contentReferences) {
        this.contentReferences = contentReferences;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder contents(final GitHubWebhookAppPermissionsActions contents) {
        this.contents = contents;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder deployments(final GitHubWebhookAppPermissionsActions deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder discussions(final GitHubWebhookAppPermissionsActions discussions) {
        this.discussions = discussions;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder emails(final GitHubWebhookAppPermissionsActions emails) {
        this.emails = emails;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder environments(final GitHubWebhookAppPermissionsActions environments) {
        this.environments = environments;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder issues(final GitHubWebhookAppPermissionsActions issues) {
        this.issues = issues;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder keys(final GitHubWebhookAppPermissionsActions keys) {
        this.keys = keys;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder members(final GitHubWebhookAppPermissionsActions members) {
        this.members = members;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder metadata(final GitHubWebhookAppPermissionsActions metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationAdministration(final GitHubWebhookAppPermissionsActions organizationAdministration) {
        this.organizationAdministration = organizationAdministration;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationHooks(final GitHubWebhookAppPermissionsActions organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationPackages(final GitHubWebhookAppPermissionsActions organizationPackages) {
        this.organizationPackages = organizationPackages;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationPlan(final GitHubWebhookAppPermissionsActions organizationPlan) {
        this.organizationPlan = organizationPlan;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationProjects(final GitHubWebhookAppPermissionsOrganizationProjects organizationProjects) {
        this.organizationProjects = organizationProjects;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationSecrets(final GitHubWebhookAppPermissionsActions organizationSecrets) {
        this.organizationSecrets = organizationSecrets;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationSelfHostedRunners(final GitHubWebhookAppPermissionsActions organizationSelfHostedRunners) {
        this.organizationSelfHostedRunners = organizationSelfHostedRunners;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder organizationUserBlocking(final GitHubWebhookAppPermissionsActions organizationUserBlocking) {
        this.organizationUserBlocking = organizationUserBlocking;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder packages(final GitHubWebhookAppPermissionsActions packages) {
        this.packages = packages;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder pages(final GitHubWebhookAppPermissionsActions pages) {
        this.pages = pages;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder pullRequests(final GitHubWebhookAppPermissionsActions pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder repositoryHooks(final GitHubWebhookAppPermissionsActions repositoryHooks) {
        this.repositoryHooks = repositoryHooks;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder repositoryProjects(final GitHubWebhookAppPermissionsActions repositoryProjects) {
        this.repositoryProjects = repositoryProjects;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder secretScanningAlerts(final GitHubWebhookAppPermissionsActions secretScanningAlerts) {
        this.secretScanningAlerts = secretScanningAlerts;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder secrets(final GitHubWebhookAppPermissionsActions secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder securityEvents(final GitHubWebhookAppPermissionsActions securityEvents) {
        this.securityEvents = securityEvents;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder securityScanningAlert(final GitHubWebhookAppPermissionsActions securityScanningAlert) {
        this.securityScanningAlert = securityScanningAlert;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder singleFile(final GitHubWebhookAppPermissionsActions singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder statuses(final GitHubWebhookAppPermissionsActions statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder vulnerabilityAlerts(final GitHubWebhookAppPermissionsActions vulnerabilityAlerts) {
        this.vulnerabilityAlerts = vulnerabilityAlerts;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissionsBuilder workflows(final GitHubWebhookAppPermissionsActions workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions build() {
        return new GitHubWebhookIssueCommentEditedIssuePerformedViaGithubAppPermissions(actions, administration, checks, contentReferences, contents, deployments, discussions, emails, environments, issues, keys, members, metadata, organizationAdministration, organizationHooks, organizationPackages, organizationPlan, organizationProjects, organizationSecrets, organizationSelfHostedRunners, organizationUserBlocking, packages, pages, pullRequests, repositoryHooks, repositoryProjects, secretScanningAlerts, secrets, securityEvents, securityScanningAlert, singleFile, statuses, vulnerabilityAlerts, workflows);
    }
}
