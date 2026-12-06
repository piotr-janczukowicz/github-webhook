package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder {

    private GitHubWebhookMarketplacePurchaseAccount account;
    private String billingCycle;
    private Instant freeTrialEndsOn;
    private Instant nextBillingDate;
    private Boolean onFreeTrial;
    private GitHubWebhookMarketplacePurchasePlan plan;
    private int unitCount;

    private GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder() {}

    public static GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder builder() {
        return new GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder();
    }

    public static GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder builder(final GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase from) {
        return new GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder()
                .account(from.account())
                .billingCycle(from.billingCycle())
                .freeTrialEndsOn(from.freeTrialEndsOn())
                .nextBillingDate(from.nextBillingDate())
                .onFreeTrial(from.onFreeTrial())
                .plan(from.plan())
                .unitCount(from.unitCount());
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder account(final GitHubWebhookMarketplacePurchaseAccount account) {
        this.account = account;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder billingCycle(final String billingCycle) {
        this.billingCycle = billingCycle;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder freeTrialEndsOn(final Instant freeTrialEndsOn) {
        this.freeTrialEndsOn = freeTrialEndsOn;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder nextBillingDate(final Instant nextBillingDate) {
        this.nextBillingDate = nextBillingDate;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder onFreeTrial(final Boolean onFreeTrial) {
        this.onFreeTrial = onFreeTrial;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder plan(final GitHubWebhookMarketplacePurchasePlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchaseBuilder unitCount(final int unitCount) {
        this.unitCount = unitCount;
        return this;
    }

    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase build() {
        return new GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase(account, billingCycle, freeTrialEndsOn, nextBillingDate, onFreeTrial, plan, unitCount);
    }
}
