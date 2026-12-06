package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookInstallationBuilder {

    private long id;
    private GitHubWebhookIntegrationOwner account;
    private GitHubWebhookInstallationRepositorySelection repositorySelection;
    private String accessTokensUrl;
    private String repositoriesUrl;
    private String htmlUrl;
    private long appId;
    private String clientId;
    private long targetId;
    private String targetType;
    private GitHubWebhookAppPermissions permissions;
    private List<String> events;
    private Instant createdAt;
    private Instant updatedAt;
    private String singleFileName;
    private Boolean hasMultipleSingleFiles;
    private List<String> singleFilePaths;
    private String appSlug;
    private GitHubWebhookSimpleUser suspendedBy;
    private Instant suspendedAt;
    private String contactEmail;

    private GitHubWebhookInstallationBuilder() {}

    public static GitHubWebhookInstallationBuilder builder() {
        return new GitHubWebhookInstallationBuilder();
    }

    public static GitHubWebhookInstallationBuilder builder(final GitHubWebhookInstallation from) {
        return new GitHubWebhookInstallationBuilder()
                .id(from.id())
                .account(from.account())
                .repositorySelection(from.repositorySelection())
                .accessTokensUrl(from.accessTokensUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .htmlUrl(from.htmlUrl())
                .appId(from.appId())
                .clientId(from.clientId())
                .targetId(from.targetId())
                .targetType(from.targetType())
                .permissions(from.permissions())
                .events(from.events())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .singleFileName(from.singleFileName())
                .hasMultipleSingleFiles(from.hasMultipleSingleFiles())
                .singleFilePaths(from.singleFilePaths())
                .appSlug(from.appSlug())
                .suspendedBy(from.suspendedBy())
                .suspendedAt(from.suspendedAt())
                .contactEmail(from.contactEmail());
    }

    public GitHubWebhookInstallationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookInstallationBuilder account(final GitHubWebhookIntegrationOwner account) {
        this.account = account;
        return this;
    }

    public GitHubWebhookInstallationBuilder repositorySelection(final GitHubWebhookInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubWebhookInstallationBuilder accessTokensUrl(final String accessTokensUrl) {
        this.accessTokensUrl = accessTokensUrl;
        return this;
    }

    public GitHubWebhookInstallationBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubWebhookInstallationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookInstallationBuilder appId(final long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubWebhookInstallationBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubWebhookInstallationBuilder targetId(final long targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitHubWebhookInstallationBuilder targetType(final String targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitHubWebhookInstallationBuilder permissions(final GitHubWebhookAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubWebhookInstallationBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubWebhookInstallationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookInstallationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookInstallationBuilder singleFileName(final String singleFileName) {
        this.singleFileName = singleFileName;
        return this;
    }

    public GitHubWebhookInstallationBuilder hasMultipleSingleFiles(final Boolean hasMultipleSingleFiles) {
        this.hasMultipleSingleFiles = hasMultipleSingleFiles;
        return this;
    }

    public GitHubWebhookInstallationBuilder singleFilePaths(final List<String> singleFilePaths) {
        this.singleFilePaths = singleFilePaths;
        return this;
    }

    public GitHubWebhookInstallationBuilder appSlug(final String appSlug) {
        this.appSlug = appSlug;
        return this;
    }

    public GitHubWebhookInstallationBuilder suspendedBy(final GitHubWebhookSimpleUser suspendedBy) {
        this.suspendedBy = suspendedBy;
        return this;
    }

    public GitHubWebhookInstallationBuilder suspendedAt(final Instant suspendedAt) {
        this.suspendedAt = suspendedAt;
        return this;
    }

    public GitHubWebhookInstallationBuilder contactEmail(final String contactEmail) {
        this.contactEmail = contactEmail;
        return this;
    }

    public GitHubWebhookInstallation build() {
        return new GitHubWebhookInstallation(id, account, repositorySelection, accessTokensUrl, repositoriesUrl, htmlUrl, appId, clientId, targetId, targetType, permissions, events, createdAt, updatedAt, singleFileName, hasMultipleSingleFiles, singleFilePaths, appSlug, suspendedBy, suspendedAt, contactEmail);
    }
}
