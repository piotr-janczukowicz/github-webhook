package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSponsorshipTierChangedChangesTierBuilder {

    private GitHubWebhookSponsorshipTier from;

    private GitHubWebhookSponsorshipTierChangedChangesTierBuilder() {}

    public static GitHubWebhookSponsorshipTierChangedChangesTierBuilder builder() {
        return new GitHubWebhookSponsorshipTierChangedChangesTierBuilder();
    }

    public static GitHubWebhookSponsorshipTierChangedChangesTierBuilder builder(final GitHubWebhookSponsorshipTierChangedChangesTier source) {
        return new GitHubWebhookSponsorshipTierChangedChangesTierBuilder()
                .from(source.from());
    }

    public GitHubWebhookSponsorshipTierChangedChangesTierBuilder from(final GitHubWebhookSponsorshipTier from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookSponsorshipTierChangedChangesTier build() {
        return new GitHubWebhookSponsorshipTierChangedChangesTier(from);
    }
}
