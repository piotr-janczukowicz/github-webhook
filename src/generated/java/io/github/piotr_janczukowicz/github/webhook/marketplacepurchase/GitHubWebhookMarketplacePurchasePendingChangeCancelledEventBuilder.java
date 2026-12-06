package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder {

    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase marketplacePurchase;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder() {}

    public static GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder builder() {
        return new GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder();
    }

    public static GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder builder(final GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent from) {
        return new GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder()
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .marketplacePurchase(from.marketplacePurchase())
                .organization(from.organization())
                .previousMarketplacePurchase(from.previousMarketplacePurchase())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder marketplacePurchase(final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase marketplacePurchase) {
        this.marketplacePurchase = marketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder previousMarketplacePurchase(final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase) {
        this.previousMarketplacePurchase = previousMarketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent build() {
        return new GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent(effectiveDate, enterprise, installation, marketplacePurchase, organization, previousMarketplacePurchase, repository, sender);
    }
}
