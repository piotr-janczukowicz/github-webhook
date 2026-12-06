package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookSponsorshipTierChangedChanges(GitHubWebhookSponsorshipTierChangedChangesTier tier) {
    public GitHubWebhookSponsorshipTierChangedChanges {
        requireNonNull(tier, "tier");
    }
}
