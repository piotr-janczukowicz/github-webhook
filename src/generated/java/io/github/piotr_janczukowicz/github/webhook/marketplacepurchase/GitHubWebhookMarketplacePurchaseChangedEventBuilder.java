package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchaseChangedEventBuilder {

    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMarketplacePurchase marketplacePurchase;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase previousMarketplacePurchase;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMarketplacePurchaseChangedEventBuilder() {}

    public static GitHubWebhookMarketplacePurchaseChangedEventBuilder builder() {
        return new GitHubWebhookMarketplacePurchaseChangedEventBuilder();
    }

    public static GitHubWebhookMarketplacePurchaseChangedEventBuilder builder(final GitHubWebhookMarketplacePurchaseChangedEvent from) {
        return new GitHubWebhookMarketplacePurchaseChangedEventBuilder()
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .marketplacePurchase(from.marketplacePurchase())
                .organization(from.organization())
                .previousMarketplacePurchase(from.previousMarketplacePurchase())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder marketplacePurchase(final GitHubWebhookMarketplacePurchase marketplacePurchase) {
        this.marketplacePurchase = marketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder previousMarketplacePurchase(final GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase previousMarketplacePurchase) {
        this.previousMarketplacePurchase = previousMarketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedEvent build() {
        return new GitHubWebhookMarketplacePurchaseChangedEvent(effectiveDate, enterprise, installation, marketplacePurchase, organization, previousMarketplacePurchase, repository, sender);
    }
}
