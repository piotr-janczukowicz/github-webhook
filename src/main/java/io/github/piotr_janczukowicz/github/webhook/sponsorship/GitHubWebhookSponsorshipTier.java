package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSponsorshipTier(
        Instant createdAt,

        String description,
        @Nullable Boolean isCustomAmmount,
        @Nullable Boolean isCustomAmount,
        boolean isOneTime,
        int monthlyPriceInCents,
        int monthlyPriceInDollars,
        String name,
        String nodeId) {
    public GitHubWebhookSponsorshipTier {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(description, "description");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
    }
}
