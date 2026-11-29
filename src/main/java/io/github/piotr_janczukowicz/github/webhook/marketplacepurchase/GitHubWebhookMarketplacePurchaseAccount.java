package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookMarketplacePurchaseAccount(
        long id,
        String login,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String organizationBillingEmail,
        String type) {
    public GitHubWebhookMarketplacePurchaseAccount {
        requireNonNull(login, "login");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(type, "type");
    }
}
