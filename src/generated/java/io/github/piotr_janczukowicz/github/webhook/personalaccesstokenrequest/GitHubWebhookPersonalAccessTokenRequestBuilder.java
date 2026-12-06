package io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookInstallationCreatedRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookPersonalAccessTokenRequestBuilder {

    private long id;
    private GitHubWebhookSimpleUser owner;
    private GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsAdded;
    private GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsUpgraded;
    private GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsResult;
    private GitHubWebhookPersonalAccessTokenRequestRepositorySelection repositorySelection;
    private Integer repositoryCount;
    private List<GitHubWebhookInstallationCreatedRepository> repositories;
    private Instant createdAt;
    private long tokenId;
    private String tokenName;
    private boolean tokenExpired;
    private Instant tokenExpiresAt;
    private Instant tokenLastUsedAt;

    private GitHubWebhookPersonalAccessTokenRequestBuilder() {}

    public static GitHubWebhookPersonalAccessTokenRequestBuilder builder() {
        return new GitHubWebhookPersonalAccessTokenRequestBuilder();
    }

    public static GitHubWebhookPersonalAccessTokenRequestBuilder builder(final GitHubWebhookPersonalAccessTokenRequest from) {
        return new GitHubWebhookPersonalAccessTokenRequestBuilder()
                .id(from.id())
                .owner(from.owner())
                .permissionsAdded(from.permissionsAdded())
                .permissionsUpgraded(from.permissionsUpgraded())
                .permissionsResult(from.permissionsResult())
                .repositorySelection(from.repositorySelection())
                .repositoryCount(from.repositoryCount())
                .repositories(from.repositories())
                .createdAt(from.createdAt())
                .tokenId(from.tokenId())
                .tokenName(from.tokenName())
                .tokenExpired(from.tokenExpired())
                .tokenExpiresAt(from.tokenExpiresAt())
                .tokenLastUsedAt(from.tokenLastUsedAt());
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder owner(final GitHubWebhookSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder permissionsAdded(final GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsAdded) {
        this.permissionsAdded = permissionsAdded;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder permissionsUpgraded(final GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsUpgraded) {
        this.permissionsUpgraded = permissionsUpgraded;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder permissionsResult(final GitHubWebhookPersonalAccessTokenRequestPermissionsAdded permissionsResult) {
        this.permissionsResult = permissionsResult;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder repositorySelection(final GitHubWebhookPersonalAccessTokenRequestRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder repositoryCount(final Integer repositoryCount) {
        this.repositoryCount = repositoryCount;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder repositories(final List<GitHubWebhookInstallationCreatedRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder tokenId(final long tokenId) {
        this.tokenId = tokenId;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder tokenName(final String tokenName) {
        this.tokenName = tokenName;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder tokenExpired(final boolean tokenExpired) {
        this.tokenExpired = tokenExpired;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequestBuilder tokenLastUsedAt(final Instant tokenLastUsedAt) {
        this.tokenLastUsedAt = tokenLastUsedAt;
        return this;
    }

    public GitHubWebhookPersonalAccessTokenRequest build() {
        return new GitHubWebhookPersonalAccessTokenRequest(id, owner, permissionsAdded, permissionsUpgraded, permissionsResult, repositorySelection, repositoryCount, repositories, createdAt, tokenId, tokenName, tokenExpired, tokenExpiresAt, tokenLastUsedAt);
    }
}
