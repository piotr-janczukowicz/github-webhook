package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSponsorshipTierChangedChanges(GitHubWebhookSponsorshipTierChangedChangesTier tier) {
    public GitHubWebhookSponsorshipTierChangedChanges {
        requireNonNull(tier, "tier");
    }
}
