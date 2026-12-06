package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMarketplacePurchaseAccountBuilder {

    private long id;
    private String login;
    private String nodeId;
    private String organizationBillingEmail;
    private String type;

    private GitHubWebhookMarketplacePurchaseAccountBuilder() {}

    public static GitHubWebhookMarketplacePurchaseAccountBuilder builder() {
        return new GitHubWebhookMarketplacePurchaseAccountBuilder();
    }

    public static GitHubWebhookMarketplacePurchaseAccountBuilder builder(final GitHubWebhookMarketplacePurchaseAccount from) {
        return new GitHubWebhookMarketplacePurchaseAccountBuilder()
                .id(from.id())
                .login(from.login())
                .nodeId(from.nodeId())
                .organizationBillingEmail(from.organizationBillingEmail())
                .type(from.type());
    }

    public GitHubWebhookMarketplacePurchaseAccountBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseAccountBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseAccountBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseAccountBuilder organizationBillingEmail(final String organizationBillingEmail) {
        this.organizationBillingEmail = organizationBillingEmail;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseAccountBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseAccount build() {
        return new GitHubWebhookMarketplacePurchaseAccount(id, login, nodeId, organizationBillingEmail, type);
    }
}
