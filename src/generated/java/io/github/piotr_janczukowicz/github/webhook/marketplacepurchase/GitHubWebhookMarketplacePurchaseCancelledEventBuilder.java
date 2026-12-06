package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchaseCancelledEventBuilder {

    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMarketplacePurchase marketplacePurchase;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMarketplacePurchaseCancelledEventBuilder() {}

    public static GitHubWebhookMarketplacePurchaseCancelledEventBuilder builder() {
        return new GitHubWebhookMarketplacePurchaseCancelledEventBuilder();
    }

    public static GitHubWebhookMarketplacePurchaseCancelledEventBuilder builder(final GitHubWebhookMarketplacePurchaseCancelledEvent from) {
        return new GitHubWebhookMarketplacePurchaseCancelledEventBuilder()
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .marketplacePurchase(from.marketplacePurchase())
                .organization(from.organization())
                .previousMarketplacePurchase(from.previousMarketplacePurchase())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder marketplacePurchase(final GitHubWebhookMarketplacePurchase marketplacePurchase) {
        this.marketplacePurchase = marketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder previousMarketplacePurchase(final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase) {
        this.previousMarketplacePurchase = previousMarketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseCancelledEvent build() {
        return new GitHubWebhookMarketplacePurchaseCancelledEvent(effectiveDate, enterprise, installation, marketplacePurchase, organization, previousMarketplacePurchase, repository, sender);
    }
}
