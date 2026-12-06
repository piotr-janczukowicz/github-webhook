package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchasePendingChangeEventBuilder {

    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMarketplacePurchase marketplacePurchase;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookMarketplacePurchase previousMarketplacePurchase;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMarketplacePurchasePendingChangeEventBuilder() {}

    public static GitHubWebhookMarketplacePurchasePendingChangeEventBuilder builder() {
        return new GitHubWebhookMarketplacePurchasePendingChangeEventBuilder();
    }

    public static GitHubWebhookMarketplacePurchasePendingChangeEventBuilder builder(final GitHubWebhookMarketplacePurchasePendingChangeEvent from) {
        return new GitHubWebhookMarketplacePurchasePendingChangeEventBuilder()
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .marketplacePurchase(from.marketplacePurchase())
                .organization(from.organization())
                .previousMarketplacePurchase(from.previousMarketplacePurchase())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder marketplacePurchase(final GitHubWebhookMarketplacePurchase marketplacePurchase) {
        this.marketplacePurchase = marketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder previousMarketplacePurchase(final GitHubWebhookMarketplacePurchase previousMarketplacePurchase) {
        this.previousMarketplacePurchase = previousMarketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeEvent build() {
        return new GitHubWebhookMarketplacePurchasePendingChangeEvent(effectiveDate, enterprise, installation, marketplacePurchase, organization, previousMarketplacePurchase, repository, sender);
    }
}
