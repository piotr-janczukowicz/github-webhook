package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSponsorshipTierChangedChangesBuilder {

    private GitHubWebhookSponsorshipTierChangedChangesTier tier;

    private GitHubWebhookSponsorshipTierChangedChangesBuilder() {}

    public static GitHubWebhookSponsorshipTierChangedChangesBuilder builder() {
        return new GitHubWebhookSponsorshipTierChangedChangesBuilder();
    }

    public static GitHubWebhookSponsorshipTierChangedChangesBuilder builder(final GitHubWebhookSponsorshipTierChangedChanges from) {
        return new GitHubWebhookSponsorshipTierChangedChangesBuilder()
                .tier(from.tier());
    }

    public GitHubWebhookSponsorshipTierChangedChangesBuilder tier(final GitHubWebhookSponsorshipTierChangedChangesTier tier) {
        this.tier = tier;
        return this;
    }

    public GitHubWebhookSponsorshipTierChangedChanges build() {
        return new GitHubWebhookSponsorshipTierChangedChanges(tier);
    }
}
