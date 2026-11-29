package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookMarketplacePurchasePlan(
        List<@Nullable String> bullets,
        String description,
        boolean hasFreeTrial,
        long id,
        int monthlyPriceInCents,
        String name,
        GitHubWebhookMarketplacePurchasePlanPriceModel priceModel,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String unitName,
        int yearlyPriceInCents) {
    public GitHubWebhookMarketplacePurchasePlan {
        requireNonNull(bullets, "bullets");
        requireNonNull(description, "description");
        requireNonNull(name, "name");
        requireNonNull(priceModel, "priceModel");
    }
}
