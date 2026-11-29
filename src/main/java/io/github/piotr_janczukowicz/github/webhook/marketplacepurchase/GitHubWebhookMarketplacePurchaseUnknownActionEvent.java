package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookMarketplacePurchaseUnknownActionEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookMarketplacePurchaseEvent {
    public GitHubWebhookMarketplacePurchaseUnknownActionEvent {
        requireNonNull(payload, "payload");
    }
}
