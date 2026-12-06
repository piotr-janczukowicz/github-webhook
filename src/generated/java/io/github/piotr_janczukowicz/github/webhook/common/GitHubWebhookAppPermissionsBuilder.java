package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookAppPermissionsBuilder {

    private GitHubWebhookAppPermissionsActions actions;
    private GitHubWebhookAppPermissionsActions administration;
    private GitHubWebhookAppPermissionsActions artifactMetadata;
    private GitHubWebhookAppPermissionsActions attestations;
    private GitHubWebhookAppPermissionsActions checks;
    private GitHubWebhookAppPermissionsActions codeQuality;
    private GitHubWebhookAppPermissionsActions codespaces;
    private GitHubWebhookAppPermissionsActions contents;
    private GitHubWebhookAppPermissionsActions dependabotSecrets;
    private GitHubWebhookAppPermissionsActions deployments;
    private GitHubWebhookAppPermissionsActions discussions;
    private GitHubWebhookAppPermissionsActions environments;
    private GitHubWebhookAppPermissionsActions issues;
    private GitHubWebhookAppPermissionsActions mergeQueues;
    private GitHubWebhookAppPermissionsActions metadata;
    private GitHubWebhookAppPermissionsActions packages;
    private GitHubWebhookAppPermissionsActions pages;
    private GitHubWebhookAppPermissionsActions pullRequests;
    private GitHubWebhookAppPermissionsActions repositoryCustomProperties;
    private GitHubWebhookAppPermissionsActions repositoryHooks;
    private GitHubWebhookAppPermissionsOrganizationProjects repositoryProjects;
    private GitHubWebhookAppPermissionsActions secretScanningAlerts;
    private GitHubWebhookAppPermissionsActions secrets;
    private GitHubWebhookAppPermissionsActions securityEvents;
    private GitHubWebhookAppPermissionsActions singleFile;
    private GitHubWebhookAppPermissionsActions statuses;
    private GitHubWebhookAppPermissionsActions vulnerabilityAlerts;
    private GitHubWebhookAppPermissionsProfile workflows;
    private GitHubWebhookAppPermissionsActions customPropertiesForOrganizations;
    private GitHubWebhookAppPermissionsActions members;
    private GitHubWebhookAppPermissionsActions organizationAdministration;
    private GitHubWebhookAppPermissionsActions organizationCustomRoles;
    private GitHubWebhookAppPermissionsActions organizationCustomOrgRoles;
    private GitHubWebhookAppPermissionsOrganizationProjects organizationCustomProperties;
    private GitHubWebhookAppPermissionsActions organizationCopilotSeatManagement;
    private GitHubWebhookAppPermissionsActions organizationCopilotAgentSettings;
    private GitHubWebhookAppPermissionsOrganizationCopilotRequests organizationCopilotRequests;
    private GitHubWebhookAppPermissionsOrganizationProjects organizationExternalPropertiesForRepos;
    private GitHubWebhookAppPermissionsActions organizationAnnouncementBanners;
    private GitHubWebhookAppPermissionsOrganizationCopilotRequests organizationEvents;
    private GitHubWebhookAppPermissionsActions organizationHooks;
    private GitHubWebhookAppPermissionsActions organizationPersonalAccessTokens;
    private GitHubWebhookAppPermissionsActions organizationPersonalAccessTokenRequests;
    private GitHubWebhookAppPermissionsOrganizationCopilotRequests organizationPlan;
    private GitHubWebhookAppPermissionsOrganizationProjects organizationProjects;
    private GitHubWebhookAppPermissionsActions organizationPackages;
    private GitHubWebhookAppPermissionsActions organizationSecrets;
    private GitHubWebhookAppPermissionsActions organizationSelfHostedRunners;
    private GitHubWebhookAppPermissionsActions organizationUserBlocking;
    private GitHubWebhookAppPermissionsActions emailAddresses;
    private GitHubWebhookAppPermissionsActions followers;
    private GitHubWebhookAppPermissionsActions gitSshKeys;
    private GitHubWebhookAppPermissionsActions gpgKeys;
    private GitHubWebhookAppPermissionsActions interactionLimits;
    private GitHubWebhookAppPermissionsProfile profile;
    private GitHubWebhookAppPermissionsActions starring;
    private GitHubWebhookAppPermissionsOrganizationProjects enterpriseCustomPropertiesForOrganizations;
    private GitHubWebhookAppPermissionsActions enterpriseAdministration;
    private GitHubWebhookAppPermissionsActions enterpriseOrganizationInstallations;
    private GitHubWebhookAppPermissionsActions enterpriseOrganizationInstallationRepositories;
    private GitHubWebhookAppPermissionsActions enterpriseCustomProperties;

    private GitHubWebhookAppPermissionsBuilder() {}

    public static GitHubWebhookAppPermissionsBuilder builder() {
        return new GitHubWebhookAppPermissionsBuilder();
    }

    public static GitHubWebhookAppPermissionsBuilder builder(final GitHubWebhookAppPermissions from) {
        return new GitHubWebhookAppPermissionsBuilder()
                .actions(from.actions())
                .administration(from.administration())
                .artifactMetadata(from.artifactMetadata())
                .attestations(from.attestations())
                .checks(from.checks())
                .codeQuality(from.codeQuality())
                .codespaces(from.codespaces())
                .contents(from.contents())
                .dependabotSecrets(from.dependabotSecrets())
                .deployments(from.deployments())
                .discussions(from.discussions())
                .environments(from.environments())
                .issues(from.issues())
                .mergeQueues(from.mergeQueues())
                .metadata(from.metadata())
                .packages(from.packages())
                .pages(from.pages())
                .pullRequests(from.pullRequests())
                .repositoryCustomProperties(from.repositoryCustomProperties())
                .repositoryHooks(from.repositoryHooks())
                .repositoryProjects(from.repositoryProjects())
                .secretScanningAlerts(from.secretScanningAlerts())
                .secrets(from.secrets())
                .securityEvents(from.securityEvents())
                .singleFile(from.singleFile())
                .statuses(from.statuses())
                .vulnerabilityAlerts(from.vulnerabilityAlerts())
                .workflows(from.workflows())
                .customPropertiesForOrganizations(from.customPropertiesForOrganizations())
                .members(from.members())
                .organizationAdministration(from.organizationAdministration())
                .organizationCustomRoles(from.organizationCustomRoles())
                .organizationCustomOrgRoles(from.organizationCustomOrgRoles())
                .organizationCustomProperties(from.organizationCustomProperties())
                .organizationCopilotSeatManagement(from.organizationCopilotSeatManagement())
                .organizationCopilotAgentSettings(from.organizationCopilotAgentSettings())
                .organizationCopilotRequests(from.organizationCopilotRequests())
                .organizationExternalPropertiesForRepos(from.organizationExternalPropertiesForRepos())
                .organizationAnnouncementBanners(from.organizationAnnouncementBanners())
                .organizationEvents(from.organizationEvents())
                .organizationHooks(from.organizationHooks())
                .organizationPersonalAccessTokens(from.organizationPersonalAccessTokens())
                .organizationPersonalAccessTokenRequests(from.organizationPersonalAccessTokenRequests())
                .organizationPlan(from.organizationPlan())
                .organizationProjects(from.organizationProjects())
                .organizationPackages(from.organizationPackages())
                .organizationSecrets(from.organizationSecrets())
                .organizationSelfHostedRunners(from.organizationSelfHostedRunners())
                .organizationUserBlocking(from.organizationUserBlocking())
                .emailAddresses(from.emailAddresses())
                .followers(from.followers())
                .gitSshKeys(from.gitSshKeys())
                .gpgKeys(from.gpgKeys())
                .interactionLimits(from.interactionLimits())
                .profile(from.profile())
                .starring(from.starring())
                .enterpriseCustomPropertiesForOrganizations(from.enterpriseCustomPropertiesForOrganizations())
                .enterpriseAdministration(from.enterpriseAdministration())
                .enterpriseOrganizationInstallations(from.enterpriseOrganizationInstallations())
                .enterpriseOrganizationInstallationRepositories(from.enterpriseOrganizationInstallationRepositories())
                .enterpriseCustomProperties(from.enterpriseCustomProperties());
    }

    public GitHubWebhookAppPermissionsBuilder actions(final GitHubWebhookAppPermissionsActions actions) {
        this.actions = actions;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder administration(final GitHubWebhookAppPermissionsActions administration) {
        this.administration = administration;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder artifactMetadata(final GitHubWebhookAppPermissionsActions artifactMetadata) {
        this.artifactMetadata = artifactMetadata;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder attestations(final GitHubWebhookAppPermissionsActions attestations) {
        this.attestations = attestations;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder checks(final GitHubWebhookAppPermissionsActions checks) {
        this.checks = checks;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder codeQuality(final GitHubWebhookAppPermissionsActions codeQuality) {
        this.codeQuality = codeQuality;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder codespaces(final GitHubWebhookAppPermissionsActions codespaces) {
        this.codespaces = codespaces;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder contents(final GitHubWebhookAppPermissionsActions contents) {
        this.contents = contents;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder dependabotSecrets(final GitHubWebhookAppPermissionsActions dependabotSecrets) {
        this.dependabotSecrets = dependabotSecrets;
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

    public GitHubWebhookAppPermissionsBuilder environments(final GitHubWebhookAppPermissionsActions environments) {
        this.environments = environments;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder issues(final GitHubWebhookAppPermissionsActions issues) {
        this.issues = issues;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder mergeQueues(final GitHubWebhookAppPermissionsActions mergeQueues) {
        this.mergeQueues = mergeQueues;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder metadata(final GitHubWebhookAppPermissionsActions metadata) {
        this.metadata = metadata;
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

    public GitHubWebhookAppPermissionsBuilder repositoryCustomProperties(final GitHubWebhookAppPermissionsActions repositoryCustomProperties) {
        this.repositoryCustomProperties = repositoryCustomProperties;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder repositoryHooks(final GitHubWebhookAppPermissionsActions repositoryHooks) {
        this.repositoryHooks = repositoryHooks;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder repositoryProjects(final GitHubWebhookAppPermissionsOrganizationProjects repositoryProjects) {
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

    public GitHubWebhookAppPermissionsBuilder singleFile(final GitHubWebhookAppPermissionsActions singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder statuses(final GitHubWebhookAppPermissionsActions statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder vulnerabilityAlerts(final GitHubWebhookAppPermissionsActions vulnerabilityAlerts) {
        this.vulnerabilityAlerts = vulnerabilityAlerts;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder workflows(final GitHubWebhookAppPermissionsProfile workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder customPropertiesForOrganizations(final GitHubWebhookAppPermissionsActions customPropertiesForOrganizations) {
        this.customPropertiesForOrganizations = customPropertiesForOrganizations;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder members(final GitHubWebhookAppPermissionsActions members) {
        this.members = members;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationAdministration(final GitHubWebhookAppPermissionsActions organizationAdministration) {
        this.organizationAdministration = organizationAdministration;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationCustomRoles(final GitHubWebhookAppPermissionsActions organizationCustomRoles) {
        this.organizationCustomRoles = organizationCustomRoles;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationCustomOrgRoles(final GitHubWebhookAppPermissionsActions organizationCustomOrgRoles) {
        this.organizationCustomOrgRoles = organizationCustomOrgRoles;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationCustomProperties(final GitHubWebhookAppPermissionsOrganizationProjects organizationCustomProperties) {
        this.organizationCustomProperties = organizationCustomProperties;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationCopilotSeatManagement(final GitHubWebhookAppPermissionsActions organizationCopilotSeatManagement) {
        this.organizationCopilotSeatManagement = organizationCopilotSeatManagement;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationCopilotAgentSettings(final GitHubWebhookAppPermissionsActions organizationCopilotAgentSettings) {
        this.organizationCopilotAgentSettings = organizationCopilotAgentSettings;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationCopilotRequests(final GitHubWebhookAppPermissionsOrganizationCopilotRequests organizationCopilotRequests) {
        this.organizationCopilotRequests = organizationCopilotRequests;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationExternalPropertiesForRepos(final GitHubWebhookAppPermissionsOrganizationProjects organizationExternalPropertiesForRepos) {
        this.organizationExternalPropertiesForRepos = organizationExternalPropertiesForRepos;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationAnnouncementBanners(final GitHubWebhookAppPermissionsActions organizationAnnouncementBanners) {
        this.organizationAnnouncementBanners = organizationAnnouncementBanners;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationEvents(final GitHubWebhookAppPermissionsOrganizationCopilotRequests organizationEvents) {
        this.organizationEvents = organizationEvents;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationHooks(final GitHubWebhookAppPermissionsActions organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationPersonalAccessTokens(final GitHubWebhookAppPermissionsActions organizationPersonalAccessTokens) {
        this.organizationPersonalAccessTokens = organizationPersonalAccessTokens;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationPersonalAccessTokenRequests(final GitHubWebhookAppPermissionsActions organizationPersonalAccessTokenRequests) {
        this.organizationPersonalAccessTokenRequests = organizationPersonalAccessTokenRequests;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationPlan(final GitHubWebhookAppPermissionsOrganizationCopilotRequests organizationPlan) {
        this.organizationPlan = organizationPlan;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationProjects(final GitHubWebhookAppPermissionsOrganizationProjects organizationProjects) {
        this.organizationProjects = organizationProjects;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder organizationPackages(final GitHubWebhookAppPermissionsActions organizationPackages) {
        this.organizationPackages = organizationPackages;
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

    public GitHubWebhookAppPermissionsBuilder emailAddresses(final GitHubWebhookAppPermissionsActions emailAddresses) {
        this.emailAddresses = emailAddresses;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder followers(final GitHubWebhookAppPermissionsActions followers) {
        this.followers = followers;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder gitSshKeys(final GitHubWebhookAppPermissionsActions gitSshKeys) {
        this.gitSshKeys = gitSshKeys;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder gpgKeys(final GitHubWebhookAppPermissionsActions gpgKeys) {
        this.gpgKeys = gpgKeys;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder interactionLimits(final GitHubWebhookAppPermissionsActions interactionLimits) {
        this.interactionLimits = interactionLimits;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder profile(final GitHubWebhookAppPermissionsProfile profile) {
        this.profile = profile;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder starring(final GitHubWebhookAppPermissionsActions starring) {
        this.starring = starring;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder enterpriseCustomPropertiesForOrganizations(final GitHubWebhookAppPermissionsOrganizationProjects enterpriseCustomPropertiesForOrganizations) {
        this.enterpriseCustomPropertiesForOrganizations = enterpriseCustomPropertiesForOrganizations;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder enterpriseAdministration(final GitHubWebhookAppPermissionsActions enterpriseAdministration) {
        this.enterpriseAdministration = enterpriseAdministration;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder enterpriseOrganizationInstallations(final GitHubWebhookAppPermissionsActions enterpriseOrganizationInstallations) {
        this.enterpriseOrganizationInstallations = enterpriseOrganizationInstallations;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder enterpriseOrganizationInstallationRepositories(final GitHubWebhookAppPermissionsActions enterpriseOrganizationInstallationRepositories) {
        this.enterpriseOrganizationInstallationRepositories = enterpriseOrganizationInstallationRepositories;
        return this;
    }

    public GitHubWebhookAppPermissionsBuilder enterpriseCustomProperties(final GitHubWebhookAppPermissionsActions enterpriseCustomProperties) {
        this.enterpriseCustomProperties = enterpriseCustomProperties;
        return this;
    }

    public GitHubWebhookAppPermissions build() {
        return new GitHubWebhookAppPermissions(actions, administration, artifactMetadata, attestations, checks, codeQuality, codespaces, contents, dependabotSecrets, deployments, discussions, environments, issues, mergeQueues, metadata, packages, pages, pullRequests, repositoryCustomProperties, repositoryHooks, repositoryProjects, secretScanningAlerts, secrets, securityEvents, singleFile, statuses, vulnerabilityAlerts, workflows, customPropertiesForOrganizations, members, organizationAdministration, organizationCustomRoles, organizationCustomOrgRoles, organizationCustomProperties, organizationCopilotSeatManagement, organizationCopilotAgentSettings, organizationCopilotRequests, organizationExternalPropertiesForRepos, organizationAnnouncementBanners, organizationEvents, organizationHooks, organizationPersonalAccessTokens, organizationPersonalAccessTokenRequests, organizationPlan, organizationProjects, organizationPackages, organizationSecrets, organizationSelfHostedRunners, organizationUserBlocking, emailAddresses, followers, gitSshKeys, gpgKeys, interactionLimits, profile, starring, enterpriseCustomPropertiesForOrganizations, enterpriseAdministration, enterpriseOrganizationInstallations, enterpriseOrganizationInstallationRepositories, enterpriseCustomProperties);
    }
}
