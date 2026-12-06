package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookMarketplacePurchasePlanBuilder {

    private List<@Nullable String> bullets;
    private String description;
    private boolean hasFreeTrial;
    private long id;
    private int monthlyPriceInCents;
    private String name;
    private GitHubWebhookMarketplacePurchasePlanPriceModel priceModel;
    private String unitName;
    private int yearlyPriceInCents;

    private GitHubWebhookMarketplacePurchasePlanBuilder() {}

    public static GitHubWebhookMarketplacePurchasePlanBuilder builder() {
        return new GitHubWebhookMarketplacePurchasePlanBuilder();
    }

    public static GitHubWebhookMarketplacePurchasePlanBuilder builder(final GitHubWebhookMarketplacePurchasePlan from) {
        return new GitHubWebhookMarketplacePurchasePlanBuilder()
                .bullets(from.bullets())
                .description(from.description())
                .hasFreeTrial(from.hasFreeTrial())
                .id(from.id())
                .monthlyPriceInCents(from.monthlyPriceInCents())
                .name(from.name())
                .priceModel(from.priceModel())
                .unitName(from.unitName())
                .yearlyPriceInCents(from.yearlyPriceInCents());
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder bullets(final List<@Nullable String> bullets) {
        this.bullets = bullets;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder hasFreeTrial(final boolean hasFreeTrial) {
        this.hasFreeTrial = hasFreeTrial;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder monthlyPriceInCents(final int monthlyPriceInCents) {
        this.monthlyPriceInCents = monthlyPriceInCents;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder priceModel(final GitHubWebhookMarketplacePurchasePlanPriceModel priceModel) {
        this.priceModel = priceModel;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder unitName(final String unitName) {
        this.unitName = unitName;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlanBuilder yearlyPriceInCents(final int yearlyPriceInCents) {
        this.yearlyPriceInCents = yearlyPriceInCents;
        return this;
    }

    public GitHubWebhookMarketplacePurchasePlan build() {
        return new GitHubWebhookMarketplacePurchasePlan(bullets, description, hasFreeTrial, id, monthlyPriceInCents, name, priceModel, unitName, yearlyPriceInCents);
    }
}
