package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase(
        GitHubWebhookMarketplacePurchaseAccount account,
        String billingCycle,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant freeTrialEndsOn,

        @Nullable String nextBillingDate,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean onFreeTrial,
        GitHubWebhookMarketplacePurchasePlan plan,
        int unitCount) {
    public GitHubWebhookMarketplacePurchaseChangedPreviousMarketplacePurchase {
        requireNonNull(account, "account");
        requireNonNull(billingCycle, "billingCycle");
        requireNonNull(plan, "plan");
    }
}
