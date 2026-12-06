package io.github.piotr_janczukowicz.github.webhook.checksuite;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsActions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsOrganizationProjects;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAppPermissionsProfile;

@Generated
public final class GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder {

    private GitHubWebhookAppPermissionsActions actions;
    private GitHubWebhookAppPermissionsActions administration;
    private GitHubWebhookAppPermissionsActions artifactMetadata;
    private GitHubWebhookAppPermissionsActions attestations;
    private GitHubWebhookAppPermissionsActions checks;
    private GitHubWebhookAppPermissionsActions codeQuality;
    private GitHubWebhookAppPermissionsActions contentReferences;
    private GitHubWebhookAppPermissionsActions contents;
    private GitHubWebhookAppPermissionsProfile copilotRequests;
    private GitHubWebhookAppPermissionsActions deployments;
    private GitHubWebhookAppPermissionsActions discussions;
    private GitHubWebhookAppPermissionsActions drives;
    private GitHubWebhookAppPermissionsActions emails;
    private GitHubWebhookAppPermissionsActions environments;
    private GitHubWebhookAppPermissionsActions issues;
    private GitHubWebhookAppPermissionsActions keys;
    private GitHubWebhookAppPermissionsActions members;
    private GitHubWebhookAppPermissionsActions mergeQueues;
    private GitHubWebhookAppPermissionsActions metadata;
    private GitHubWebhookAppPermissionsActions models;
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

    private GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder() {}

    public static GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder builder() {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder();
    }

    public static GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder builder(final GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions from) {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder()
                .actions(from.actions())
                .administration(from.administration())
                .artifactMetadata(from.artifactMetadata())
                .attestations(from.attestations())
                .checks(from.checks())
                .codeQuality(from.codeQuality())
                .contentReferences(from.contentReferences())
                .contents(from.contents())
                .copilotRequests(from.copilotRequests())
                .deployments(from.deployments())
                .discussions(from.discussions())
                .drives(from.drives())
                .emails(from.emails())
                .environments(from.environments())
                .issues(from.issues())
                .keys(from.keys())
                .members(from.members())
                .mergeQueues(from.mergeQueues())
                .metadata(from.metadata())
                .models(from.models())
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

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder actions(final GitHubWebhookAppPermissionsActions actions) {
        this.actions = actions;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder administration(final GitHubWebhookAppPermissionsActions administration) {
        this.administration = administration;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder artifactMetadata(final GitHubWebhookAppPermissionsActions artifactMetadata) {
        this.artifactMetadata = artifactMetadata;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder attestations(final GitHubWebhookAppPermissionsActions attestations) {
        this.attestations = attestations;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder checks(final GitHubWebhookAppPermissionsActions checks) {
        this.checks = checks;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder codeQuality(final GitHubWebhookAppPermissionsActions codeQuality) {
        this.codeQuality = codeQuality;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder contentReferences(final GitHubWebhookAppPermissionsActions contentReferences) {
        this.contentReferences = contentReferences;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder contents(final GitHubWebhookAppPermissionsActions contents) {
        this.contents = contents;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder copilotRequests(final GitHubWebhookAppPermissionsProfile copilotRequests) {
        this.copilotRequests = copilotRequests;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder deployments(final GitHubWebhookAppPermissionsActions deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder discussions(final GitHubWebhookAppPermissionsActions discussions) {
        this.discussions = discussions;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder drives(final GitHubWebhookAppPermissionsActions drives) {
        this.drives = drives;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder emails(final GitHubWebhookAppPermissionsActions emails) {
        this.emails = emails;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder environments(final GitHubWebhookAppPermissionsActions environments) {
        this.environments = environments;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder issues(final GitHubWebhookAppPermissionsActions issues) {
        this.issues = issues;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder keys(final GitHubWebhookAppPermissionsActions keys) {
        this.keys = keys;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder members(final GitHubWebhookAppPermissionsActions members) {
        this.members = members;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder mergeQueues(final GitHubWebhookAppPermissionsActions mergeQueues) {
        this.mergeQueues = mergeQueues;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder metadata(final GitHubWebhookAppPermissionsActions metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder models(final GitHubWebhookAppPermissionsActions models) {
        this.models = models;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationAdministration(final GitHubWebhookAppPermissionsActions organizationAdministration) {
        this.organizationAdministration = organizationAdministration;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationHooks(final GitHubWebhookAppPermissionsActions organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationPackages(final GitHubWebhookAppPermissionsActions organizationPackages) {
        this.organizationPackages = organizationPackages;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationPlan(final GitHubWebhookAppPermissionsActions organizationPlan) {
        this.organizationPlan = organizationPlan;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationProjects(final GitHubWebhookAppPermissionsOrganizationProjects organizationProjects) {
        this.organizationProjects = organizationProjects;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationSecrets(final GitHubWebhookAppPermissionsActions organizationSecrets) {
        this.organizationSecrets = organizationSecrets;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationSelfHostedRunners(final GitHubWebhookAppPermissionsActions organizationSelfHostedRunners) {
        this.organizationSelfHostedRunners = organizationSelfHostedRunners;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder organizationUserBlocking(final GitHubWebhookAppPermissionsActions organizationUserBlocking) {
        this.organizationUserBlocking = organizationUserBlocking;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder packages(final GitHubWebhookAppPermissionsActions packages) {
        this.packages = packages;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder pages(final GitHubWebhookAppPermissionsActions pages) {
        this.pages = pages;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder pullRequests(final GitHubWebhookAppPermissionsActions pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder repositoryHooks(final GitHubWebhookAppPermissionsActions repositoryHooks) {
        this.repositoryHooks = repositoryHooks;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder repositoryProjects(final GitHubWebhookAppPermissionsOrganizationProjects repositoryProjects) {
        this.repositoryProjects = repositoryProjects;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder secretScanningAlerts(final GitHubWebhookAppPermissionsActions secretScanningAlerts) {
        this.secretScanningAlerts = secretScanningAlerts;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder secrets(final GitHubWebhookAppPermissionsActions secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder securityEvents(final GitHubWebhookAppPermissionsActions securityEvents) {
        this.securityEvents = securityEvents;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder securityScanningAlert(final GitHubWebhookAppPermissionsActions securityScanningAlert) {
        this.securityScanningAlert = securityScanningAlert;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder singleFile(final GitHubWebhookAppPermissionsActions singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder statuses(final GitHubWebhookAppPermissionsActions statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder vulnerabilityAlerts(final GitHubWebhookAppPermissionsActions vulnerabilityAlerts) {
        this.vulnerabilityAlerts = vulnerabilityAlerts;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissionsBuilder workflows(final GitHubWebhookAppPermissionsActions workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions build() {
        return new GitHubWebhookCheckSuiteRequestedCheckSuiteAppPermissions(actions, administration, artifactMetadata, attestations, checks, codeQuality, contentReferences, contents, copilotRequests, deployments, discussions, drives, emails, environments, issues, keys, members, mergeQueues, metadata, models, organizationAdministration, organizationHooks, organizationPackages, organizationPlan, organizationProjects, organizationSecrets, organizationSelfHostedRunners, organizationUserBlocking, packages, pages, pullRequests, repositoryHooks, repositoryProjects, secretScanningAlerts, secrets, securityEvents, securityScanningAlert, singleFile, statuses, vulnerabilityAlerts, workflows);
    }
}
