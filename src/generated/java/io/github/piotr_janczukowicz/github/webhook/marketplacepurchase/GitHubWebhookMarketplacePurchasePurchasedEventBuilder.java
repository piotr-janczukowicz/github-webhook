package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchasePurchasedEventBuilder {

    private Instant effectiveDate;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMarketplacePurchase marketplacePurchase;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMarketplacePurchasePurchasedEventBuilder() {}

    public static GitHubWebhookMarketplacePurchasePurchasedEventBuilder builder() {
        return new GitHubWebhookMarketplacePurchasePurchasedEventBuilder();
    }

    public static GitHubWebhookMarketplacePurchasePurchasedEventBuilder builder(final GitHubWebhookMarketplacePurchasePurchasedEvent from) {
        return new GitHubWebhookMarketplacePurchasePurchasedEventBuilder()
                .effectiveDate(from.effectiveDate())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .marketplacePurchase(from.marketplacePurchase())
                .organization(from.organization())
                .previousMarketplacePurchase(from.previousMarketplacePurchase())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder marketplacePurchase(final GitHubWebhookMarketplacePurchase marketplacePurchase) {
        this.marketplacePurchase = marketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder previousMarketplacePurchase(final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase) {
        this.previousMarketplacePurchase = previousMarketplacePurchase;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePurchasedEvent build() {
        return new GitHubWebhookMarketplacePurchasePurchasedEvent(effectiveDate, enterprise, installation, marketplacePurchase, organization, previousMarketplacePurchase, repository, sender);
    }
}
