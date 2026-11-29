package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent(
        Instant effectiveDate,

        @Nullable GitHubWebhookEnterprise enterprise,
        @Nullable GitHubWebhookSimpleInstallation installation,
        GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase marketplacePurchase,
        @Nullable GitHubWebhookOrganizationSimple organization,
        @Nullable GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchase previousMarketplacePurchase,
        @Nullable GitHubWebhookForkRepository repository,
        GitHubWebhookSimpleUser sender)
        implements GitHubWebhookMarketplacePurchaseEvent {
    public GitHubWebhookMarketplacePurchasePendingChangeCancelledEvent {
        requireNonNull(effectiveDate, "effectiveDate");
        requireNonNull(marketplacePurchase, "marketplacePurchase");
        requireNonNull(sender, "sender");
    }
}
